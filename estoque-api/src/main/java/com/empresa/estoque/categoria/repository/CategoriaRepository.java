package com.empresa.estoque.categoria.repository;

import com.empresa.estoque.categoria.model.Categoria;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {

  boolean existsByNome(String nome);

  boolean existsByNomeAndIdNot(String nome, Long id);

  List<Categoria> findByAtivoTrue();
}
