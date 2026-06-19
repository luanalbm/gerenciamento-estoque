package com.empresa.estoque.produto.api;

import com.empresa.estoque.movimentacao.model.enums.TipoMovimentacao;
import com.empresa.estoque.produto.model.Produto;

public interface ProdutoInternalApiService {

  /**
   * Busca a entidade Produto por identificador.
   *
   * @param id
   * @return produto encontrado
   */
  Produto buscarEntidade(Long id);

  /**
   * Altera e valida a quantidade de estoque de um produto.
   *
   * @param idProduto
   * @param quantidade
   * @return
   */
  Produto alterarEstoqueProduto(Long idProduto, Integer quantidade,
      TipoMovimentacao tipoMovimentacao);
}
