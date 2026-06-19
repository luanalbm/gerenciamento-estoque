package com.empresa.estoque.categoria.service.validator;

import com.empresa.estoque.infra.excecao.NegocioException;
import com.empresa.estoque.categoria.repository.CategoriaRepository;
import com.empresa.estoque.produto.service.ProdutoConsultaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CategoriaValidator {

  private final CategoriaRepository categoriaRepository;
  private final ProdutoConsultaService produtoConsultaService;

  public void validarNovoNomeCategoria(String nome) {
    if (categoriaRepository.existsByNome(nome)) {
      throw new NegocioException("Já existe uma categoria com o nome: " + nome);
    }
  }

  public void validarNomeCategoriaExistente(Long id, String nome) {
    if (categoriaRepository.existsByNomeAndIdNot(nome, id)) {
      throw new NegocioException("Já existe uma categoria com o nome: " + nome);
    }
  }

  public void isPermitidaExclusaoCategoria(Long id) {
    Boolean existemProdutosCategoria = produtoConsultaService.existemProdutosPorCategoriaId(id);
    if (existemProdutosCategoria) {
      throw new NegocioException("Não é permitido excluir categorias que contém produtos.");
    }
  }
}