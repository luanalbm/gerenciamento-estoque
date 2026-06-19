package com.empresa.estoque.movimentacao.service;

import com.empresa.estoque.movimentacao.model.MovimentacaoEstoque;
import com.empresa.estoque.produto.api.ProdutoInternalApiService;
import com.empresa.estoque.movimentacao.repository.MovimentacaoRepository;
import com.empresa.estoque.movimentacao.service.dto.MovimentacaoRequest;
import com.empresa.estoque.movimentacao.service.dto.MovimentacaoResponse;
import com.empresa.estoque.movimentacao.service.mapper.MovimentacaoMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class MovimentacaoServiceImpl implements MovimentacaoService {

  private final MovimentacaoRepository movimentacaoRepository;
  private final MovimentacaoMapper movimentacaoMapper;
  private final ProdutoInternalApiService produtoInternalApiService;

  /**
   * Registra uma movimentação de estoque (entrada ou saída) para um produto.
   *
   * @param produtoId identificador do produto
   * @param request   dados da movimentação
   * @return movimentação registrada
   */
  @Override
  @Transactional
  public MovimentacaoResponse registrar(Long produtoId, MovimentacaoRequest request) {
    log.info("Registrando movimentação produtoId={} tipo={} quantidade={}", produtoId,
        request.tipo(), request.quantidade());

    MovimentacaoEstoque movimentacao = movimentacaoMapper.toEntity(request);
    movimentacao.setProduto(
        produtoInternalApiService.alterarEstoqueProduto(produtoId, request.quantidade(), request.tipo()));

    MovimentacaoEstoque salvo = movimentacaoRepository.save(movimentacao);
    log.info("Movimentação salva id={} produtoId={} tipo={} quantidade={}", salvo.getId(),
        produtoId, salvo.getTipo(), salvo.getQuantidade());

    return movimentacaoMapper.toResponse(salvo);
  }
}
