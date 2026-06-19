package com.empresa.estoque.service;

import com.empresa.estoque.domain.Categoria;
import com.empresa.estoque.service.dto.CategoriaRequest;
import com.empresa.estoque.service.dto.CategoriaResponse;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoriaService {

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

  Categoria buscarEntidade(Long id);
}
