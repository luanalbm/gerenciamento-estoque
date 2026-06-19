package com.empresa.estoque.service;

import com.empresa.estoque.domain.Produto;
import com.empresa.estoque.repository.ProdutoRepository;
import com.empresa.estoque.service.dto.ProdutoRequest;
import com.empresa.estoque.service.dto.ProdutoResponse;
import com.empresa.estoque.service.mapper.ProdutoMapper;
import com.empresa.estoque.service.validator.ProdutoValidator;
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
  private final CategoriaService categoriaService;
  private final ProdutoConsultaService produtoConsultaService;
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

    Produto salvo = produtoRepository.save(criarNovoEntityProduto(request));
    log.info("Produto criado id={} sku={}", salvo.getId(), salvo.getSku());
    return produtoMapper.toResponse(salvo);
  }

  private Produto criarNovoEntityProduto(ProdutoRequest request) {
    Produto produto = produtoMapper.toEntity(request);
    produto.setCategoria(categoriaService.buscarEntidade(request.categoriaId()));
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
    Produto produto = produtoConsultaService.buscarEntidade(id);
    produtoValidator.validarSkuExistente(request.sku(), id);

    produtoMapper.updateFromDto(request, produto);
    produto.setCategoria(categoriaService.buscarEntidade(request.categoriaId()));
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
    Produto produto = produtoConsultaService.buscarEntidade(id);
    produto.setAtivo(false);
    produtoRepository.save(produto);
    log.debug("Produto desativado id={}", id);
  }

}
