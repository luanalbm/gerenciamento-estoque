package com.empresa.estoque.movimentacao.service.mapper;

import com.empresa.estoque.movimentacao.model.MovimentacaoEstoque;
import com.empresa.estoque.movimentacao.service.dto.MovimentacaoRequest;
import com.empresa.estoque.movimentacao.service.dto.MovimentacaoResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

/**
 * Mapper para conversão entre MovimentacaoEstoque, MovimentacaoRequest e MovimentacaoResponse.
 */
@Mapper(componentModel = "spring")
public interface MovimentacaoMapper {

  /**
   * Converte uma entidade MovimentacaoEstoque para MovimentacaoResponse.
   *
   * @param movimentacao a entidade MovimentacaoEstoque
   * @return a resposta MovimentacaoResponse
   */
  @Mapping(target = "produtoId", source = "produto.id")
  @Mapping(target = "produtoNome", source = "produto.nome")
  MovimentacaoResponse toResponse(MovimentacaoEstoque movimentacao);

  /**
   * Converte um request MovimentacaoRequest para a entidade MovimentacaoEstoque.
   *
   * @param request o request MovimentacaoRequest
   * @return a entidade MovimentacaoEstoque
   */
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "produto", ignore = true)
  @Mapping(target = "criadoEm", ignore = true)
  MovimentacaoEstoque toEntity(MovimentacaoRequest request);
}
