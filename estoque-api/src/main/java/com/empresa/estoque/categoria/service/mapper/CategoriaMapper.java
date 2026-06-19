package com.empresa.estoque.categoria.service.mapper;

import com.empresa.estoque.categoria.model.Categoria;
import com.empresa.estoque.categoria.service.dto.CategoriaRequest;
import com.empresa.estoque.categoria.service.dto.CategoriaResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

/**
 * Mapper para conversão entre Categoria, CategoriaRequest e CategoriaResponse.
 */
@Mapper(componentModel = "spring")
public interface CategoriaMapper {

  /**
   * Converte uma entidade Categoria para CategoriaResponse.
   *
   * @param categoria a entidade Categoria
   * @return a resposta CategoriaResponse
   */
  CategoriaResponse toResponse(Categoria categoria);

  /**
   * Converte um request CategoriaRequest para a entidade Categoria.
   *
   * @param request o request CategoriaRequest
   * @return a entidade Categoria
   */
  @Mapping(target = "id", ignore = true)
  @Mapping(target = "criadoEm", ignore = true)
  Categoria toEntity(CategoriaRequest request);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  void updateFromDto(CategoriaRequest request, @MappingTarget Categoria categoria);
}
