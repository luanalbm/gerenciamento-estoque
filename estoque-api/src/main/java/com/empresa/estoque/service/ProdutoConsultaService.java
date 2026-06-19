package com.empresa.estoque.service;

import com.empresa.estoque.domain.Produto;
import com.empresa.estoque.service.dto.PageResponse;
import com.empresa.estoque.service.dto.ProdutoResponse;
import org.springframework.data.domain.Pageable;

public interface ProdutoConsultaService {

  /**
   * Lista produtos com filtros e paginação.
   *
   * @param nome        filtro por nome (parcial)
   * @param categoriaId filtro por categoria
   * @param ativo       filtro por flag ativo
   * @param pageable    paginação
   * @return página de produtos
   */
  PageResponse<ProdutoResponse> listar(String nome, Long categoriaId, Boolean ativo,
      Pageable pageable);

  /**
   * Busca um produto por identificador.
   *
   * @param id identificador do produto
   * @return produto encontrado
   */
  ProdutoResponse buscarPorId(Long id);

  /**
   * Busca a entidade Produto por identificador.
   *
   * @param id
   * @return produto encontrado
   */
  Produto buscarEntidade(Long id);
}
