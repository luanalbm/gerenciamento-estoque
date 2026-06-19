package com.empresa.estoque.categoria.api;

import com.empresa.estoque.categoria.model.Categoria;
import com.empresa.estoque.categoria.repository.CategoriaRepository;
import com.empresa.estoque.categoria.service.dto.CategoriaResponse;
import com.empresa.estoque.categoria.service.mapper.CategoriaMapper;
import com.empresa.estoque.infra.excecao.RecursoNaoEncontradoException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
@Slf4j
public class CategoriaInternalApiServiceImpl implements CategoriaInternalApiService {

  private final CategoriaRepository categoriaRepository;

  /**
   * Busca uma categoria pelo identificador.
   *
   * @param id identificador da categoria
   * @return categoria encontrada
   */
  @Override
  public Categoria buscarEntidade(Long id) {
    return categoriaRepository.findById(id)
        .orElseThrow(() -> {
          log.warn("Categoria não encontrada id={}", id);
          return new RecursoNaoEncontradoException("Categoria não encontrada: " + id);
        });
  }
}
