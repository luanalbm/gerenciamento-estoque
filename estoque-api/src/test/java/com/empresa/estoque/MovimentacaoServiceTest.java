package com.empresa.estoque;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.empresa.estoque.domain.Categoria;
import com.empresa.estoque.domain.Produto;
import com.empresa.estoque.domain.enums.TipoMovimentacao;
import com.empresa.estoque.infra.excecao.EstoqueInsuficienteException;
import com.empresa.estoque.repository.CategoriaRepository;
import com.empresa.estoque.repository.ProdutoRepository;
import com.empresa.estoque.service.MovimentacaoService;
import com.empresa.estoque.service.dto.MovimentacaoRequest;
import com.empresa.estoque.service.dto.MovimentacaoResponse;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
class MovimentacaoServiceTest {

  @Autowired
  private MovimentacaoService movimentacaoService;

  @Autowired
  private ProdutoRepository produtoRepository;

  @Autowired
  private CategoriaRepository categoriaRepository;

  private Produto produto;

  @BeforeEach
  void setUp() {
    Categoria categoria = new Categoria();
    categoria.setNome("Categoria Teste " + System.nanoTime());
    categoriaRepository.save(categoria);

    produto = new Produto();
    produto.setSku("SKU-TEST-" + System.nanoTime());
    produto.setNome("Produto Teste");
    produto.setPreco(BigDecimal.TEN);
    produto.setQuantidadeEstoque(10);
    produto.setCategoria(categoria);
    produtoRepository.save(produto);
  }

  @Test
  void deveAumentarEstoque_quandoMovimentacaoEntrada() {
    MovimentacaoRequest request = new MovimentacaoRequest(TipoMovimentacao.ENTRADA, 5, "Reposição");

    MovimentacaoResponse response = movimentacaoService.registrar(produto.getId(), request);

    Produto atualizado = produtoRepository.findById(produto.getId()).orElseThrow();
    assertThat(response.tipo()).isEqualTo(TipoMovimentacao.ENTRADA);
    assertThat(atualizado.getQuantidadeEstoque()).isEqualTo(15);
  }

  @Test
  void deveReduzirEstoque_quandoMovimentacaoSaida() {
    MovimentacaoRequest request = new MovimentacaoRequest(TipoMovimentacao.SAIDA, 3, "Venda");

    movimentacaoService.registrar(produto.getId(), request);

    Produto atualizado = produtoRepository.findById(produto.getId()).orElseThrow();
    assertThat(atualizado.getQuantidadeEstoque()).isEqualTo(7);
  }

  @Test
  void deveRejeitar_quandoSaidaDeixarEstoqueNegativo() {
    MovimentacaoRequest request = new MovimentacaoRequest(TipoMovimentacao.SAIDA, 20,
        "Venda excessiva");

    assertThatThrownBy(() -> movimentacaoService.registrar(produto.getId(), request))
        .isInstanceOf(EstoqueInsuficienteException.class)
        .hasMessageContaining("Estoque insuficiente");
  }

  @Test
  void estoqueNaoPodeSerNegativo_quandoSaidaExataDoEstoque() {
    MovimentacaoRequest request = new MovimentacaoRequest(TipoMovimentacao.SAIDA, 10, "Zeragem");

    movimentacaoService.registrar(produto.getId(), request);

    Produto atualizado = produtoRepository.findById(produto.getId()).orElseThrow();
    assertThat(atualizado.getQuantidadeEstoque()).isZero();
  }
}
