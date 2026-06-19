package com.empresa.estoque.categoria.service;

import com.empresa.estoque.categoria.service.dto.CategoriaRequest;
import com.empresa.estoque.categoria.service.dto.CategoriaResponse;

public interface CategoriaService {

  /**
   * Cria uma nova categoria.
   *
   * @param request dados da categoria
   * @return categoria criada
   */
  CategoriaResponse criar(CategoriaRequest request);

  /**
   * Atualiza uma categoria existente.
   *
   * @param id      identificador da categoria
   * @param request dados de atualização
   * @return categoria atualizada
   */
  CategoriaResponse atualizar(Long id, CategoriaRequest request);

  /**
   * Desativa (soft-delete) uma categoria.
   *
   * @param id identificador da categoria
   */
  void deletar(Long id);

}
