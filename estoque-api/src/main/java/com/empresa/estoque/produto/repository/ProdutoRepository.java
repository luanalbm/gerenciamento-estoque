package com.empresa.estoque.produto.repository;

import com.empresa.estoque.produto.model.Produto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ProdutoRepository extends JpaRepository<Produto, Long>,
    JpaSpecificationExecutor<Produto> {

  boolean existsBySku(String sku);

  boolean existsBySkuAndIdNot(String sku, Long id);

  @EntityGraph(attributePaths = "categoria")
  @Override
  Page<Produto> findAll(Specification<Produto> spec, Pageable pageable);

  boolean existsByCategoriaId(Long categoriaId);
}
