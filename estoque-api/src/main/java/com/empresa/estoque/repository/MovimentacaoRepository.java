package com.empresa.estoque.repository;

import com.empresa.estoque.domain.MovimentacaoEstoque;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovimentacaoRepository extends JpaRepository<MovimentacaoEstoque, Long> {

  Page<MovimentacaoEstoque> findByProdutoId(Long produtoId, Pageable pageable);
}
