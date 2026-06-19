package com.empresa.estoque.movimentacao.service;

import com.empresa.estoque.movimentacao.service.dto.MovimentacaoResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface MovimentacaoConsultaService {

  /**
   * Lista movimentações de um produto com paginação.
   *
   * @param produtoId identificador do produto
   * @param pageable  paginação
   * @return página de movimentações
   */
  Page<MovimentacaoResponse> listarPorProduto(Long produtoId, Pageable pageable);
}
