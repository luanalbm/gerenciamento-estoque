package com.empresa.estoque.service;

import com.empresa.estoque.domain.MovimentacaoEstoque;
import com.empresa.estoque.domain.Produto;
import com.empresa.estoque.domain.enums.TipoMovimentacao;
import com.empresa.estoque.infra.excecao.EstoqueInsuficienteException;
import com.empresa.estoque.infra.excecao.RecursoNaoEncontradoException;
import com.empresa.estoque.repository.MovimentacaoRepository;
import com.empresa.estoque.repository.ProdutoRepository;
import com.empresa.estoque.service.dto.MovimentacaoRequest;
import com.empresa.estoque.service.dto.MovimentacaoResponse;
import com.empresa.estoque.service.mapper.MovimentacaoMapper;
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
public class MovimentacaoServiceImpl implements MovimentacaoService {

  private final MovimentacaoRepository movimentacaoRepository;
  private final ProdutoRepository produtoRepository;
  private final MovimentacaoMapper movimentacaoMapper;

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
    Produto produto = produtoRepository.findById(produtoId)
        .orElseThrow(() -> {
          log.warn("Produto não encontrado produtoId={}", produtoId);
          return new RecursoNaoEncontradoException("Produto não encontrado: " + produtoId);
        });

    int novaQuantidade = calcularEstoque(produto, request);
    log.debug("Estoque calculado produtoId={} anterior={} novo={}", produtoId,
        produto.getQuantidadeEstoque(), novaQuantidade);

    produto.setQuantidadeEstoque(novaQuantidade);

    MovimentacaoEstoque movimentacao = movimentacaoMapper.toEntity(request);
    movimentacao.setProduto(produto);

    MovimentacaoEstoque salvo = movimentacaoRepository.save(movimentacao);
    log.info("Movimentação salva id={} produtoId={} tipo={} quantidade={}", salvo.getId(),
        produtoId, salvo.getTipo(), salvo.getQuantidade());

    return movimentacaoMapper.toResponse(salvo);
  }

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

  private int calcularEstoque(Produto produto, MovimentacaoRequest request) {
    if (request.tipo() == TipoMovimentacao.SAIDA) {
      int restante = produto.getQuantidadeEstoque() - request.quantidade();
      if (restante < 0) {
        log.warn("Estoque insuficiente produtoId={} disponível={} solicitado={}", produto.getId(),
            produto.getQuantidadeEstoque(), request.quantidade());
        throw new EstoqueInsuficienteException(
            "Estoque insuficiente. Disponível: " + produto.getQuantidadeEstoque()
                + ", solicitado: " + request.quantidade());
      }
      return restante;
    }
    return produto.getQuantidadeEstoque() + request.quantidade();
  }
}
