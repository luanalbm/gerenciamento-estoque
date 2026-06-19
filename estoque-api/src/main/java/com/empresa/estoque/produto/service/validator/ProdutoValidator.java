package com.empresa.estoque.produto.service.validator;

import com.empresa.estoque.infra.excecao.NegocioException;
import com.empresa.estoque.produto.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProdutoValidator {

  private final ProdutoRepository produtoRepository;

  public void validarSkuNovo(String sku) {
    if (produtoRepository.existsBySku(sku)) {
      throw new NegocioException("Já existe um produto com o SKU: " + sku);
    }
  }

  public void validarSkuExistente(String sku, Long id) {
    if (produtoRepository.existsBySkuAndIdNot(sku, id)) {
      throw new NegocioException("Já existe um produto com o SKU: " + sku);
    }
  }
}