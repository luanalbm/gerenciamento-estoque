package com.empresa.estoque.movimentacao.service.dto;

import com.empresa.estoque.movimentacao.model.enums.TipoMovimentacao;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record MovimentacaoRequest(

    @NotNull(message = "Tipo é obrigatório")
    TipoMovimentacao tipo,

    @NotNull(message = "Quantidade é obrigatória")
    @Min(value = 1, message = "Quantidade deve ser maior que zero")
    Integer quantidade,

    String motivo
) {

}
