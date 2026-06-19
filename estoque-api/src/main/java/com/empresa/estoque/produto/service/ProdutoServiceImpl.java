package com.empresa.estoque.produto.service;

import com.empresa.estoque.categoria.api.CategoriaInternalApiService;
import com.empresa.estoque.produto.api.ProdutoInternalApiService;
import com.empresa.estoque.produto.model.Produto;
import com.empresa.estoque.movimentacao.model.enums.TipoMovimentacao;
import com.empresa.estoque.infra.excecao.EstoqueInsuficienteException;
import com.empresa.estoque.produto.repository.ProdutoRepository;
import com.empresa.estoque.produto.service.dto.ProdutoRequest;
import com.empresa.estoque.produto.service.dto.ProdutoResponse;
import com.empresa.estoque.produto.service.mapper.ProdutoMapper;
import com.empresa.estoque.produto.service.validator.ProdutoValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class ProdutoServiceImpl implements ProdutoService {

  private final ProdutoRepository produtoRepository;
  private final CategoriaInternalApiService categoriaInternalApiService;
  private final ProdutoInternalApiService produtoInternalApiService;
  private final ProdutoMapper produtoMapper;
  private final ProdutoValidator produtoValidator;

  /**
   * Cria um novo produto.
   *
   * @param request dados do produto
   * @return produto criado
   */
  @Override
  @Transactional
  public ProdutoResponse criar(ProdutoRequest request) {
    log.info("Criando produto sku='{}' nome='{}'", request.sku(), request.nome());
    produtoValidator.validarSkuNovo(request.sku());

    Produto salvo = produtoRepository.save(criarNovaEntidadeProduto(request));
    log.info("Produto criado id={} sku={}", salvo.getId(), salvo.getSku());
    return produtoMapper.toResponse(salvo);
  }

  private Produto criarNovaEntidadeProduto(ProdutoRequest request) {
    Produto produto = produtoMapper.toEntity(request);
    produto.setCategoria(categoriaInternalApiService.buscarEntidade(request.categoriaId()));
    return produto;
  }

  /**
   * Atualiza um produto existente.
   *
   * @param id      identificador do produto
   * @param request dados para atualização
   * @return produto atualizado
   */
  @Override
  @Transactional
  public ProdutoResponse atualizar(Long id, ProdutoRequest request) {
    log.info("Atualizando produto id={} sku='{}' nome='{}'", id, request.sku(), request.nome());
    Produto produto = produtoInternalApiService.buscarEntidade(id);
    produtoValidator.validarSkuExistente(request.sku(), id);

    produtoMapper.updateFromDto(request, produto);
    produto.setCategoria(categoriaInternalApiService.buscarEntidade(request.categoriaId()));
    Produto salvo = produtoRepository.save(produto);
    log.info("Produto atualizado id={}", salvo.getId());
    return produtoMapper.toResponse(salvo);
  }

  /**
   * Desativa (soft-delete) um produto.
   *
   * @param id identificador do produto
   */
  @Override
  @Transactional
  public void deletar(Long id) {
    log.info("Deletando (soft) produto id={}", id);
    Produto produto = produtoInternalApiService.buscarEntidade(id);
    produto.setAtivo(false);
    produtoRepository.save(produto);
    log.debug("Produto desativado id={}", id);
  }
}
