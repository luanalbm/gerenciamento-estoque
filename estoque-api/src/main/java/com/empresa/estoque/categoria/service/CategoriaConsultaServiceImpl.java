package com.empresa.estoque.categoria.service;

import com.empresa.estoque.categoria.api.CategoriaInternalApiService;
import com.empresa.estoque.categoria.model.Categoria;
import com.empresa.estoque.infra.excecao.RecursoNaoEncontradoException;
import com.empresa.estoque.categoria.repository.CategoriaRepository;
import com.empresa.estoque.categoria.service.dto.CategoriaResponse;
import com.empresa.estoque.categoria.service.mapper.CategoriaMapper;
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
public class CategoriaConsultaServiceImpl implements CategoriaConsultaService {

  private final CategoriaRepository categoriaRepository;
  private final CategoriaMapper categoriaMapper;
  private final CategoriaInternalApiService categoriaInternalApiService;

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
    return categoriaMapper.toResponse(categoriaInternalApiService.buscarEntidade(id));
  }
}
