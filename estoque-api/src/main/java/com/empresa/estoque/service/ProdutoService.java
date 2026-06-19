package com.empresa.estoque.service;

import com.empresa.estoque.service.dto.ProdutoRequest;
import com.empresa.estoque.service.dto.ProdutoResponse;

public interface ProdutoService {

  /**
   * Cria um novo produto.
   *
   * @param request dados do produto
   * @return produto criado
   */
  ProdutoResponse criar(ProdutoRequest request);

  /**
   * Atualiza um produto existente.
   *
   * @param id      identificador do produto
   * @param request dados para atualização
   * @return produto atualizado
   */
  ProdutoResponse atualizar(Long id, ProdutoRequest request);

  /**
   * Desativa (soft-delete) um produto.
   *
   * @param id identificador do produto
   */
  void deletar(Long id);
}
