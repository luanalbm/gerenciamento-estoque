package com.empresa.estoque.movimentacao.service;

import com.empresa.estoque.movimentacao.repository.MovimentacaoRepository;
import com.empresa.estoque.movimentacao.service.dto.MovimentacaoResponse;
import com.empresa.estoque.movimentacao.service.mapper.MovimentacaoMapper;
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
public class MovimentacaoConsultaServiceImpl implements MovimentacaoConsultaService {

  private final MovimentacaoRepository movimentacaoRepository;
  private final MovimentacaoMapper movimentacaoMapper;

  /**
   * Lista movimentações de estoque associadas a um produto.
   *
   * @param produtoId identificador do produto
   * @param pageable  paginação
   * @return página de movimentações
   */
  @Override
  public Page<MovimentacaoResponse> listarPorProduto(Long produtoId, Pageable pageable) {
    log.debug("Listando movimentações produtoId={} page={}", produtoId, pageable);
    return movimentacaoRepository.findByProdutoId(produtoId, pageable)
        .map(movimentacaoMapper::toResponse);
  }
}
