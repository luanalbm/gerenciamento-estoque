package com.empresa.estoque.categoria.service.dto;

import com.empresa.estoque.categoria.model.Categoria;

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
