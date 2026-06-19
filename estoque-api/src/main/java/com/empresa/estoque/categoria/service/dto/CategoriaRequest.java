package com.empresa.estoque.categoria.service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoriaRequest(

    @NotBlank(message = "Nome é obrigatório")
    @Size(max = 100, message = "Nome deve ter no máximo 100 caracteres")
    String nome,

    String descricao,

    Boolean ativo
) {

  public CategoriaRequest {
    if (ativo == null) {
      ativo = Boolean.TRUE;
    }
  }
}
