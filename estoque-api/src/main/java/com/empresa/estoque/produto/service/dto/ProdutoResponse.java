package com.empresa.estoque.produto.service.dto;

import com.empresa.estoque.produto.model.Produto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProdutoResponse(
    Long id,
    String sku,
    String nome,
    String descricao,
    BigDecimal preco,
    Integer quantidadeEstoque,
    Long categoriaId,
    String categoriaNome,
    Boolean ativo,
    LocalDateTime criadoEm,
    LocalDateTime atualizadoEm
) {

  public static ProdutoResponse de(Produto produto) {
    return new ProdutoResponse(
        produto.getId(),
        produto.getSku(),
        produto.getNome(),
        produto.getDescricao(),
        produto.getPreco(),
        produto.getQuantidadeEstoque(),
        produto.getCategoria().getId(),
        produto.getCategoria().getNome(),
        produto.getAtivo(),
        produto.getCriadoEm(),
        produto.getAtualizadoEm()
    );
  }
}
