package com.empresa.estoque.service;

import com.empresa.estoque.service.dto.MovimentacaoRequest;
import com.empresa.estoque.service.dto.MovimentacaoResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MovimentacaoService {

  /**
   * Registra uma movimentação de estoque para um produto.
   *
   * @param produtoId identificador do produto
   * @param request   dados da movimentação
   * @return movimentação registrada
   */
  MovimentacaoResponse registrar(Long produtoId, MovimentacaoRequest request);

  /**
   * Lista movimentações de um produto com paginação.
   *
   * @param produtoId identificador do produto
   * @param pageable  paginação
   * @return página de movimentações
   */
  Page<MovimentacaoResponse> listarPorProduto(Long produtoId, Pageable pageable);
}
