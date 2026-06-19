package com.empresa.estoque.service.dto;

import com.empresa.estoque.domain.Categoria;

import java.time.LocalDateTime;

public record CategoriaResponse(
    Long id,
    String nome,
    String descricao,
    Boolean ativo,
    LocalDateTime criadoEm
) {

  public static CategoriaResponse de(Categoria categoria) {
    return new CategoriaResponse(
        categoria.getId(),
        categoria.getNome(),
        categoria.getDescricao(),
        categoria.getAtivo(),
        categoria.getCriadoEm()
    );
  }
}
