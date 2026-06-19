package com.empresa.estoque.produto.service.mapper;

import com.empresa.estoque.produto.model.Produto;
import com.empresa.estoque.produto.service.dto.ProdutoRequest;
import com.empresa.estoque.produto.service.dto.ProdutoResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * Mapper para conversão entre Produto, ProdutoRequest e ProdutoResponse.
 */
@Mapper(componentModel = "spring")
public interface ProdutoMapper {

  /**
   * Converte uma entidade Produto para ProdutoResponse.
   *
   * @param produto a entidade Produto
   * @return a resposta ProdutoResponse
   */
  @Mapping(target = "categoriaId", source = "categoria.id")
  @Mapping(target = "categoriaNome", source = "categoria.nome")
  ProdutoResponse toResponse(Produto produto);

  /**
   * Converte um request ProdutoRequest para a entidade Produto.
   *
   * @param request o request ProdutoRequest
   * @return a entidade Produto
   */
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "quantidadeEstoque", ignore = true)
  @Mapping(target = "categoria", ignore = true)
  @Mapping(target = "versao", ignore = true)
  @Mapping(target = "criadoEm", ignore = true)
  @Mapping(target = "atualizadoEm", ignore = true)
  Produto toEntity(ProdutoRequest request);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  @Mapping(target = "categoria", ignore = true)
  void updateFromDto(ProdutoRequest request, @MappingTarget Produto produto);
}
