package com.empresa.estoque.repository;

import com.empresa.estoque.domain.Categoria;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

  boolean existsByNome(String nome);

  boolean existsByNomeAndIdNot(String nome, Long id);

  List<Categoria> findByAtivoTrue();
}
