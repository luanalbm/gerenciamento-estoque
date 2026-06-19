package com.empresa.estoque.categoria.controller;

import com.empresa.estoque.categoria.service.dto.CategoriaRequest;
import com.empresa.estoque.categoria.service.dto.CategoriaResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.ResponseStatus;

@Tag(name = "Categorias", description = "Gerenciamento de categorias de produtos")
public interface CategoriaSwagger {

  @GetMapping
  @Operation(summary = "Listar todas as categorias paginadas", description = "Retorna uma página de categorias ordenadas por nome por padrão.")
  Page<CategoriaResponse> listar(Pageable pageable);

  @GetMapping("/ativas")
  @Operation(summary = "Listar categorias ativas para seleção", description = "Retorna uma lista simples contendo apenas as categorias com status ativo.")
  List<CategoriaResponse> listarAtivas();

  @GetMapping("/{id}")
  @Operation(summary = "Buscar categoria por ID")
  @ApiResponses({
      @ApiResponse(responseCode = "200", description = "Categoria encontrada com sucesso"),
      @ApiResponse(responseCode = "404", description = "Categoria não encontrada")
  })
  CategoriaResponse buscarPorId(
      @Parameter(description = "ID numérico da categoria", required = true) Long id);

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Criar nova categoria")
  @ApiResponse(responseCode = "201", description = "Categoria criada com sucesso")
  CategoriaResponse criar(@Valid @RequestBody CategoriaRequest request);

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar categoria")
  @ApiResponses({
      @ApiResponse(responseCode = "200", description = "Categoria atualizada com sucesso"),
      @ApiResponse(responseCode = "404", description = "Categoria não encontrada")
  })
  CategoriaResponse atualizar(
      @Parameter(description = "ID da categoria a ser atualizada", required = true) Long id,
      @Valid @RequestBody CategoriaRequest request
  );

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(summary = "Excluir categoria", description = "Exclui uma categoria apenas se não houver produtos vinculados a ela.")
  @ApiResponse(responseCode = "204", description = "Categoria excluída com sucesso")
  void deletar(@Parameter(description = "ID da categoria a ser excluída", required = true) Long id);
}