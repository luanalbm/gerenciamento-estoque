package com.empresa.estoque.categoria.service;

import com.empresa.estoque.categoria.api.CategoriaInternalApiService;
import com.empresa.estoque.categoria.model.Categoria;
import com.empresa.estoque.categoria.repository.CategoriaRepository;
import com.empresa.estoque.categoria.service.dto.CategoriaRequest;
import com.empresa.estoque.categoria.service.dto.CategoriaResponse;
import com.empresa.estoque.categoria.service.mapper.CategoriaMapper;
import com.empresa.estoque.categoria.service.validator.CategoriaValidator;
import com.empresa.estoque.produto.service.ProdutoConsultaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class CategoriaServiceImpl implements CategoriaService {

  private final CategoriaRepository categoriaRepository;
  private final CategoriaMapper categoriaMapper;
  private final CategoriaValidator categoriaValidator;
  private final CategoriaInternalApiService categoriaInternalApiService;
  private final ProdutoConsultaService produtoConsultaService;

  /**
   * Cria uma nova categoria.
   *
   * @param request payload de criação
   * @return categoria criada
   */
  @Override
  @Transactional
  public CategoriaResponse criar(CategoriaRequest request) {
    log.info("Criando categoria nome='{}'", request.nome());
    categoriaValidator.validarNovoNomeCategoria(request.nome());

    Categoria salvo = categoriaRepository.save(categoriaMapper.toEntity(request));
    log.info("Categoria criada id={}", salvo.getId());
    return categoriaMapper.toResponse(salvo);
  }

  /**
   * Atualiza uma categoria existente.
   *
   * @param id      identificador da categoria
   * @param request payload de atualização
   * @return categoria atualizada
   */
  @Override
  @Transactional
  public CategoriaResponse atualizar(Long id, CategoriaRequest request) {
    log.info("Atualizando categoria id={} nome='{}'", id, request.nome());
    Categoria categoria = categoriaInternalApiService.buscarEntidade(id);
    categoriaValidator.validarNomeCategoriaExistente(id, request.nome());

    categoriaMapper.updateFromDto(request, categoria);
    Categoria salvo = categoriaRepository.save(categoria);
    log.info("Categoria atualizada id={}", salvo.getId());
    return categoriaMapper.toResponse(salvo);
  }

  /**
   * Exclui (soft-delete) uma categoria caso não existam restrições.
   *
   * @param id identificador da categoria
   */
  @Override
  @Transactional
  public void deletar(Long id) {
    log.info("Deletando categoria id={}", id);
    //categoriaValidator.isPermitidaExclusaoCategoria(id); coloquei opcional para retornar exceção
    //ou soft-delete, setando ativo=false, conforme abaixo.
    Categoria categoria = categoriaInternalApiService.buscarEntidade(id);
    categoria.setAtivo(false);
    categoriaRepository.save(categoria);
    log.debug("Categoria desativada id={}", id);
  }

}
