package com.empresa.estoque.produto.service;

import com.empresa.estoque.produto.api.ProdutoInternalApiService;
import com.empresa.estoque.produto.repository.ProdutoRepository;
import com.empresa.estoque.produto.repository.specification.ProdutoSpecification;
import com.empresa.estoque.infra.dto.PageResponse;
import com.empresa.estoque.produto.service.dto.ProdutoResponse;
import com.empresa.estoque.produto.service.mapper.ProdutoMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class ProdutoConsultaServiceImpl implements ProdutoConsultaService {

  private final ProdutoRepository produtoRepository;
  private final ProdutoMapper produtoMapper;
  private final ProdutoInternalApiService produtoInternalApiService;

  /**
   * Lista produtos com filtros e paginação.
   *
   * @param nome        filtro por nome (parcial)
   * @param categoriaId filtro por categoria
   * @param ativo       filtro por flag ativo
   * @param pageable    paginação
   * @return página de produtos
   */
  @Override
  public PageResponse<ProdutoResponse> listar(String nome, Long categoriaId, Boolean ativo,
      Pageable pageable) {
    log.debug("Listando produtos - filtro: nome='{}' categoriaId={} ativo={} page={}", nome,
        categoriaId, ativo, pageable);
    return new PageResponse<>(produtoRepository
        .findAll(ProdutoSpecification.combinar(nome, categoriaId, ativo), pageable)
        .map(produtoMapper::toResponse));
  }

  /**
   * Busca um produto por identificador.
   *
   * @param id identificador do produto
   * @return produto encontrado
   */
  @Override
  public ProdutoResponse buscarPorId(Long id) {
    log.debug("Buscando produto por id={}", id);
    return produtoMapper.toResponse(produtoInternalApiService.buscarEntidade(id));
  }

  @Override
  public Boolean existemProdutosPorCategoriaId(Long id) {
    return produtoRepository.existsByCategoriaId(id);
  }
}
