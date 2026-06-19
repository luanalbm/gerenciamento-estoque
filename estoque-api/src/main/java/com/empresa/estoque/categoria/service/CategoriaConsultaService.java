package com.empresa.estoque.categoria.service;

import com.empresa.estoque.categoria.service.dto.CategoriaResponse;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Classe de negócio que retorna as Categorias salvas.
 */
public interface CategoriaConsultaService {

  /**
   * Lista categorias paginadas.
   *
   * @param pageable paginação
   * @return página de categorias
   */
  Page<CategoriaResponse> listar(Pageable pageable);

  /**
   * Lista apenas as categorias ativas.
   *
   * @return lista de categorias ativas
   */
  List<CategoriaResponse> listarAtivas();

  /**
   * Busca uma categoria por identificador.
   *
   * @param id identificador da categoria
   * @return categoria encontrada
   */
  CategoriaResponse buscarPorId(Long id);

}
