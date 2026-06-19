package com.empresa.estoque.produto.api;

import com.empresa.estoque.infra.excecao.EstoqueInsuficienteException;
import com.empresa.estoque.infra.excecao.RecursoNaoEncontradoException;
import com.empresa.estoque.movimentacao.model.enums.TipoMovimentacao;
import com.empresa.estoque.produto.model.Produto;
import com.empresa.estoque.produto.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class ProdutoInternalApiServiceImpl implements ProdutoInternalApiService {

  private final ProdutoRepository produtoRepository;

  @Override
  public Produto buscarEntidade(Long id) {
    return produtoRepository.findById(id)
        .orElseThrow(() -> new RecursoNaoEncontradoException(
            String.format("Produto não encontrado: %d", id)));
  }

  @Override
  public Produto alterarEstoqueProduto(Long idProduto, Integer novaQuantidade,
      TipoMovimentacao tipoMovimentacao) {
    Produto produto = buscarEntidade(idProduto);

    alterarEstoqueProduto(novaQuantidade, produto, tipoMovimentacao);
    return produto;
  }

  private void alterarEstoqueProduto(Integer novaQuantidade, Produto produto,
      TipoMovimentacao tipoMovimentacao) {
    int quantidadeEstoqueAtualizada = calcularEstoque(produto, novaQuantidade, tipoMovimentacao);
    log.debug("Estoque calculado produtoId={} anterior={} novo={}", produto.getId(),
        produto.getQuantidadeEstoque(), quantidadeEstoqueAtualizada);

    produto.setQuantidadeEstoque(quantidadeEstoqueAtualizada);
  }

  private int calcularEstoque(Produto produto, Integer novaQuantidade,
      TipoMovimentacao tipoMovimentacao) {
    return switch (tipoMovimentacao) {
      case ENTRADA -> produto.getQuantidadeEstoque() + novaQuantidade;
      case SAIDA -> {
        criticarEstoqueInsuficiente(produto, novaQuantidade);
        yield produto.getQuantidadeEstoque() - novaQuantidade;
      }
    };
  }

  private static void criticarEstoqueInsuficiente(Produto produto, Integer novaQuantidade) {
    if (produto.getQuantidadeEstoque() < novaQuantidade) {
      log.warn("Estoque insuficiente produtoId={} disponível={} solicitado={}", produto.getId(),
          produto.getQuantidadeEstoque(), novaQuantidade);
      throw new EstoqueInsuficienteException(
          "Estoque insuficiente. Disponível: " + produto.getQuantidadeEstoque()
              + ", solicitado: " + novaQuantidade);
    }
  }

}
