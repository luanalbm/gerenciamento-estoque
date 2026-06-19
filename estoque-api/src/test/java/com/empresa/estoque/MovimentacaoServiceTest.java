package com.empresa.estoque;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.empresa.estoque.categoria.model.Categoria;
import com.empresa.estoque.categoria.repository.CategoriaRepository;
import com.empresa.estoque.infra.excecao.EstoqueInsuficienteException;
import com.empresa.estoque.movimentacao.model.enums.TipoMovimentacao;
import com.empresa.estoque.movimentacao.service.MovimentacaoService;
import com.empresa.estoque.movimentacao.service.dto.MovimentacaoRequest;
import com.empresa.estoque.movimentacao.service.dto.MovimentacaoResponse;
import com.empresa.estoque.produto.model.Produto;
import com.empresa.estoque.produto.repository.ProdutoRepository;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.utility.TestcontainersConfiguration;

@SpringBootTest
@Import(TestcontainersConfiguration.class)
@Transactional
@ActiveProfiles("test")
class MovimentacaoServiceTest {

  @Autowired
  private MovimentacaoService movimentacaoService;

  @Autowired
  private ProdutoRepository produtoRepository;

  @Autowired
  private CategoriaRepository categoriaRepository;

  private Produto produtoCadastrado;

  @BeforeEach
  void setUp() {
    Categoria categoria = new Categoria();
    categoria.setNome("EletronicosTest");
    categoriaRepository.save(categoria);

    Produto produto = new Produto();
    produto.setSku("PROD-123Test");
    produto.setNome("Teclado Mecânico");
    produto.setPreco(BigDecimal.TEN);
    produto.setQuantidadeEstoque(10);
    produto.setCategoria(categoria);

    produtoCadastrado = produtoRepository.save(produto);
  }

  @Nested
  @DisplayName("Cenários de Entrada de Estoque")
  class CenariosEntrada {

    @Test
    @DisplayName("Deve somar a quantidade informada ao estoque atual do produto")
    void deveAumentarEstoque_quandoMovimentacaoEntrada() {
      MovimentacaoRequest request = new MovimentacaoRequest(TipoMovimentacao.ENTRADA, 5, "Reposição de lote");

      MovimentacaoResponse response = movimentacaoService.registrar(produtoCadastrado.getId(), request);

      Produto produtoNoBanco = produtoRepository.findById(produtoCadastrado.getId()).orElseThrow();

      assertThat(response.tipo()).isEqualTo(TipoMovimentacao.ENTRADA);
      assertThat(response.quantidade()).isEqualTo(5);
      assertThat(produtoNoBanco.getQuantidadeEstoque()).isEqualTo(15); // 10 originais + 5 da entrada
    }
  }

  @Nested
  @DisplayName("Cenários de Saída de Estoque")
  class CenariosSaida {

    @Test
    @DisplayName("Deve subtrair a quantidade informada do estoque quando houver saldo suficiente")
    void deveReduzirEstoque_quandoMovimentacaoSaida() {
      MovimentacaoRequest request = new MovimentacaoRequest(TipoMovimentacao.SAIDA, 3, "Venda efetuada");

      movimentacaoService.registrar(produtoCadastrado.getId(), request);

      Produto produtoNoBanco = produtoRepository.findById(produtoCadastrado.getId()).orElseThrow();
      assertThat(produtoNoBanco.getQuantidadeEstoque()).isEqualTo(7); // 10 originais - 3 da saída
    }

    @Test
    @DisplayName("Deve permitir a saída se a quantidade for exatamente igual ao saldo em estoque")
    void estoqueNaoPodeSerNegativo_quandoSaidaExataDoEstoque() {
      MovimentacaoRequest request = new MovimentacaoRequest(TipoMovimentacao.SAIDA, 10, "Zerar estoque");

      movimentacaoService.registrar(produtoCadastrado.getId(), request);

      Produto produtoNoBanco = produtoRepository.findById(produtoCadastrado.getId()).orElseThrow();
      assertThat(produtoNoBanco.getQuantidadeEstoque()).isZero();
    }

    @Test
    @DisplayName("Deve lançar exceção e não alterar o banco quando a saída for maior que o estoque")
    void deveRejeitar_quandoSaidaDeixarEstoqueNegativo() {
      MovimentacaoRequest request = new MovimentacaoRequest(TipoMovimentacao.SAIDA, 20, "Venda acima do saldo");

      assertThatThrownBy(() -> movimentacaoService.registrar(produtoCadastrado.getId(), request))
          .isInstanceOf(EstoqueInsuficienteException.class)
          .hasMessageContaining("Estoque insuficiente");

      Produto produtoNoBanco = produtoRepository.findById(produtoCadastrado.getId()).orElseThrow();
      assertThat(produtoNoBanco.getQuantidadeEstoque()).isEqualTo(10);
    }
  }
}