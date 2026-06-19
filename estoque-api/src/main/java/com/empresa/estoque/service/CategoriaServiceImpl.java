package com.empresa.estoque.service;

import com.empresa.estoque.domain.Categoria;
import com.empresa.estoque.infra.excecao.NegocioException;
import com.empresa.estoque.infra.excecao.RecursoNaoEncontradoException;
import com.empresa.estoque.repository.CategoriaRepository;
import com.empresa.estoque.service.dto.CategoriaRequest;
import com.empresa.estoque.service.dto.CategoriaResponse;
import com.empresa.estoque.service.mapper.CategoriaMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class CategoriaServiceImpl implements CategoriaService {

  private final CategoriaRepository categoriaRepository;
  private final CategoriaMapper categoriaMapper;

  /**
   * Lista categorias com paginação.
   *
   * @param pageable informações de paginação
   * @return página de categorias
   */

  @Override
  public Page<CategoriaResponse> listar(Pageable pageable) {
    log.debug("Listando categorias page={}", pageable);
    return categoriaRepository.findAll(pageable).map(categoriaMapper::toResponse);
  }

  /**
   * Lista categorias ativas (para seleção em formulários).
   *
   * @return lista de categorias ativas
   */
  @Override
  public List<CategoriaResponse> listarAtivas() {
    log.debug("Listando categorias ativas");
    return categoriaRepository.findByAtivoTrue().stream()
        .map(categoriaMapper::toResponse)
        .toList();
  }

  /**
   * Busca uma categoria pelo identificador.
   *
   * @param id identificador da categoria
   * @return categoria encontrada
   */
  @Override
  public CategoriaResponse buscarPorId(Long id) {
    log.debug("Buscando categoria por id={}", id);
    return categoriaMapper.toResponse(buscarEntidade(id));
  }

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
    if (categoriaRepository.existsByNome(request.nome())) {
      log.warn("Categoria já existe nome={}", request.nome());
      throw new NegocioException("Já existe uma categoria com o nome: " + request.nome());
    }
    Categoria categoria = categoriaMapper.toEntity(request);
    Categoria salvo = categoriaRepository.save(categoria);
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
    Categoria categoria = buscarEntidade(id);
    if (categoriaRepository.existsByNomeAndIdNot(request.nome(), id)) {
      log.warn("Nome de categoria já existe para outro id={} nome={}", id, request.nome());
      throw new NegocioException("Já existe uma categoria com o nome: " + request.nome());
    }
    categoria.setNome(request.nome());
    categoria.setDescricao(request.descricao());
    categoria.setAtivo(request.ativo() != null ? request.ativo() : Boolean.TRUE);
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
    Categoria categoria = buscarEntidade(id);
    categoria.setAtivo(false);
    categoriaRepository.save(categoria);
    log.debug("Categoria desativada id={}", id);
  }

  @Override
  public Categoria buscarEntidade(Long id) {
    return categoriaRepository.findById(id)
        .orElseThrow(() -> {
          log.warn("Categoria não encontrada id={}", id);
          return new RecursoNaoEncontradoException("Categoria não encontrada: " + id);
        });
  }
}
