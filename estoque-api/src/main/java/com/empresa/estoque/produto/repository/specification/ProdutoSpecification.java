package com.empresa.estoque.produto.repository.specification;

import com.empresa.estoque.produto.model.Produto;
import java.util.Optional;
import org.springframework.data.jpa.domain.Specification;

public final class ProdutoSpecification {

  private ProdutoSpecification() {
  }

  public static Specification<Produto> combinar(String nome, Long categoriaId, Boolean ativo) {
    return Specification.allOf(
        comNome(nome),
        comCategoria(categoriaId),
        comAtivo(ativo)
    );
  }

  private static Specification<Produto> comNome(String nomeOpt) {
    return (produtoRoot, query, criteriaBuilder) ->
        Optional.ofNullable(nomeOpt)
            .map(nome -> criteriaBuilder
                .like(criteriaBuilder.lower(produtoRoot.get("nome")),
                    "%" + nome.toLowerCase() + "%"))
            .orElse(null);
  }

  private static Specification<Produto> comCategoria(Long categoriaIdOpt) {
    return (produtoRoot, query, criteriaBuilder) ->
        Optional.ofNullable(categoriaIdOpt)
            .map(categoriaId -> criteriaBuilder.equal(produtoRoot.get("categoria").get("id"),
                categoriaId))
            .orElse(null);
  }

  private static Specification<Produto> comAtivo(Boolean ativoOpt) {
    return (produtoRoot, query, criteriaBuilder) ->
        Optional.ofNullable(ativoOpt)
            .map(ativo -> criteriaBuilder.equal(produtoRoot.get("ativo"), ativo))
            .orElse(null);
  }
}
