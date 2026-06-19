package com.empresa.estoque.service.dto;

import com.empresa.estoque.domain.MovimentacaoEstoque;
import com.empresa.estoque.domain.enums.TipoMovimentacao;

import java.time.LocalDateTime;

public record MovimentacaoResponse(
    Long id,
    Long produtoId,
    String produtoNome,
    TipoMovimentacao tipo,
    Integer quantidade,
    String motivo,
    LocalDateTime criadoEm
) {

  public static MovimentacaoResponse de(MovimentacaoEstoque mov) {
    return new MovimentacaoResponse(
        mov.getId(),
        mov.getProduto().getId(),
        mov.getProduto().getNome(),
        mov.getTipo(),
        mov.getQuantidade(),
        mov.getMotivo(),
        mov.getCriadoEm()
    );
  }
}
