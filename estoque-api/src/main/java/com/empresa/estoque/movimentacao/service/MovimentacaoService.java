package com.empresa.estoque.movimentacao.service;

import com.empresa.estoque.movimentacao.service.dto.MovimentacaoRequest;
import com.empresa.estoque.movimentacao.service.dto.MovimentacaoResponse;

public interface MovimentacaoService {

  /**
   * Registra uma movimentação de estoque para um produto.
   *
   * @param produtoId identificador do produto
   * @param request   dados da movimentação
   * @return movimentação registrada
   */
  MovimentacaoResponse registrar(Long produtoId, MovimentacaoRequest request);

}
