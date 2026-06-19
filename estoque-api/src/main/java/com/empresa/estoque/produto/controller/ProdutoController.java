package com.empresa.estoque.produto.controller;

import com.empresa.estoque.movimentacao.service.MovimentacaoConsultaService;
import com.empresa.estoque.movimentacao.service.MovimentacaoService;
import com.empresa.estoque.produto.service.ProdutoConsultaService;
import com.empresa.estoque.produto.service.ProdutoService;
import com.empresa.estoque.movimentacao.service.dto.MovimentacaoRequest;
import com.empresa.estoque.movimentacao.service.dto.MovimentacaoResponse;
import com.empresa.estoque.infra.dto.PageResponse;
import com.empresa.estoque.produto.service.dto.ProdutoRequest;
import com.empresa.estoque.produto.service.dto.ProdutoResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/produtos")
@RequiredArgsConstructor
@Slf4j
public class ProdutoController implements ProdutoSwagger {

  private final ProdutoService produtoService;
  private final ProdutoConsultaService produtoConsultaService;
  private final MovimentacaoService movimentacaoService;
  private final MovimentacaoConsultaService movimentacaoConsultaService;

  @Override
  public PageResponse<ProdutoResponse> listar(
      @RequestParam(required = false) String nome,
      @RequestParam(required = false) Long categoriaId,
      @RequestParam(required = false) Boolean ativo,
      @PageableDefault(size = 10, sort = "id") Pageable pageable) {
    log.info("Listando produtos - nome='{}' categoriaId={} ativo={} page={}", nome, categoriaId,
        ativo, pageable);
    return produtoConsultaService.listar(nome, categoriaId, ativo, pageable);
  }

  @Override
  public ProdutoResponse buscarPorId(@PathVariable Long id) {
    log.info("Buscando produto por id={}", id);
    return produtoConsultaService.buscarPorId(id);
  }

  @Override
  public ProdutoResponse criar(@Valid @RequestBody ProdutoRequest request) {
    log.info("Criando produto sku='{}' nome='{}'", request.sku(), request.nome());
    return produtoService.criar(request);
  }

  @Override
  public ProdutoResponse atualizar(@PathVariable Long id,
      @Valid @RequestBody ProdutoRequest request) {
    log.info("Atualizando produto id={} sku='{}' nome='{}'", id, request.sku(), request.nome());
    return produtoService.atualizar(id, request);
  }

  @Override
  public void deletar(@PathVariable Long id) {
    log.info("Desativando produto id={}", id);
    produtoService.deletar(id);
  }

  @Override
  public MovimentacaoResponse registrarMovimentacao(
      @PathVariable Long id,
      @Valid @RequestBody MovimentacaoRequest request) {
    log.info("Registrando movimentação produtoId={} tipo={} quantidade={}", id, request.tipo(),
        request.quantidade());
    return movimentacaoService.registrar(id, request);
  }

  @Override
  public Page<MovimentacaoResponse> listarMovimentacoes(
      @PathVariable Long id,
      @PageableDefault(size = 10, sort = "criadoEm") Pageable pageable) {
    log.info("Listando movimentações produtoId={} page={}", id, pageable);
    return movimentacaoConsultaService.listarPorProduto(id, pageable);
  }
}