package com.empresa.estoque.controller.swagger;

import com.empresa.estoque.service.dto.MovimentacaoRequest;
import com.empresa.estoque.service.dto.MovimentacaoResponse;
import com.empresa.estoque.service.dto.PageResponse;
import com.empresa.estoque.service.dto.ProdutoRequest;
import com.empresa.estoque.service.dto.ProdutoResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springdoc.core.converters.models.PageableAsQueryParam;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;

@Tag(name = "Produtos", description = "Gerenciamento de produtos e movimentações de estoque")
public interface ProdutoSwagger {

  @GetMapping
  @Operation(summary = "Listar produtos com paginação, ordenação e filtros",
      description = "Permite filtrar a listagem por nome parcial, ID da categoria e status ativo/inativo.")
  PageResponse<ProdutoResponse> listar(
      @Parameter(description = "Filtro por nome do produto (parcial)") String nome,
      @Parameter(description = "Filtro pelo ID da categoria vinculada") Long categoriaId,
      @Parameter(description = "Filtro pelo status de ativação do produto") Boolean ativo,
      @ParameterObject Pageable pageable
  );

  @GetMapping("/{id}")
  @Operation(summary = "Buscar produto por ID")
  @ApiResponses({
      @ApiResponse(responseCode = "200", description = "Produto encontrado com sucesso"),
      @ApiResponse(responseCode = "404", description = "Produto não encontrado")
  })
  ProdutoResponse buscarPorId(@Parameter(description = "ID do produto", required = true) Long id);

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Criar novo produto")
  @ApiResponse(responseCode = "201", description = "Produto criado com sucesso")
  ProdutoResponse criar(@Valid @RequestBody ProdutoRequest request);

  @PutMapping("/{id}")
  @Operation(summary = "Atualizar produto")
  @ApiResponses({
      @ApiResponse(responseCode = "200", description = "Produto atualizado com sucesso"),
      @ApiResponse(responseCode = "404", description = "Produto não encontrado")
  })
  ProdutoResponse atualizar(
      @Parameter(description = "ID do produto a ser atualizado", required = true) Long id,
      @Valid @RequestBody ProdutoRequest request
  );

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  @Operation(summary = "Desativar produto (soft-delete)", description = "Altera a flag 'ativo' do produto para falso.")
  @ApiResponse(responseCode = "204", description = "Produto desativado com sucesso")
  void deletar(@Parameter(description = "ID do produto a ser desativado", required = true) Long id);

  @PostMapping("/{id}/movimentacoes")
  @ResponseStatus(HttpStatus.CREATED)
  @Operation(summary = "Registrar movimentação de estoque (ENTRADA ou SAIDA)",
      description = "Atualiza o saldo atual físico do estoque baseado no tipo de movimentação informada.")
  @ApiResponses({
      @ApiResponse(responseCode = "201", description = "Movimentação registrada com sucesso"),
      @ApiResponse(responseCode = "400", description = "Dados inválidos ou estoque insuficiente para SAÍDA")
  })
  MovimentacaoResponse registrarMovimentacao(
      @Parameter(description = "ID do produto que receberá a movimentação", required = true) Long id,
      @Valid @RequestBody MovimentacaoRequest request
  );

  @GetMapping("/{id}/movimentacoes")
  @Operation(summary = "Listar movimentações de estoque de um produto",
      description = "Retorna o histórico completo de entradas e saídas paginado para o produto informado.")
  Page<MovimentacaoResponse> listarMovimentacoes(
      @Parameter(description = "ID do produto", required = true) Long id,
      Pageable pageable
  );
}