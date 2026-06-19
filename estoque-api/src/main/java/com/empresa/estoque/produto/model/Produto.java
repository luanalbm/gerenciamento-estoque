package com.empresa.estoque.produto.model;

import com.empresa.estoque.categoria.model.Categoria;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "produtos")
@Getter
@Setter
@NoArgsConstructor
public class Produto {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true, length = 50)
  private String sku;

  @Column(nullable = false, length = 200)
  private String nome;

  @Column(columnDefinition = "TEXT")
  private String descricao;

  @Column(nullable = false, precision = 10, scale = 2)
  private BigDecimal preco;

  @Column(name = "quantidade_estoque", nullable = false)
  private Integer quantidadeEstoque = 0;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "categoria_id", nullable = false)
  private Categoria categoria;

  @Column(nullable = false)
  private Boolean ativo = true;

  @Version
  private Long versao;

  @Column(name = "criado_em", nullable = false, updatable = false)
  private LocalDateTime criadoEm;

  @Column(name = "atualizado_em")
  private LocalDateTime atualizadoEm;

  @PrePersist
  void prePersist() {
    criadoEm = LocalDateTime.now();
    atualizadoEm = criadoEm;
  }

  @PreUpdate
  void preUpdate() {
    atualizadoEm = LocalDateTime.now();
  }
}
