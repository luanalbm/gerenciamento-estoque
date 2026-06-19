package com.empresa.estoque.categoria.api;

import com.empresa.estoque.categoria.model.Categoria;
import com.empresa.estoque.categoria.service.dto.CategoriaResponse;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Classe de negócio que retorna as Categorias salvas.
 */
public interface CategoriaInternalApiService {

  /**
   * Busca uma categoria por identificador.
   *
   * @param id identificador da categoria
   * @return categoria encontrada
   */
  Categoria buscarEntidade(Long id);

}
