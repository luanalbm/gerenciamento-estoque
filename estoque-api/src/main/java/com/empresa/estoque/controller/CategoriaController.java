package com.empresa.estoque.controller;

import com.empresa.estoque.controller.swagger.CategoriaSwagger;
import com.empresa.estoque.service.CategoriaService;
import com.empresa.estoque.service.dto.CategoriaRequest;
import com.empresa.estoque.service.dto.CategoriaResponse;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/categorias")
@RequiredArgsConstructor
@Slf4j
public class CategoriaController implements CategoriaSwagger {

  private final CategoriaService categoriaService;

  @Override
  public Page<CategoriaResponse> listar(
      @PageableDefault(size = 10, sort = "nome") Pageable pageable) {
    log.info("Listando categorias página={}", pageable);
    return categoriaService.listar(pageable);
  }

  @Override
  public List<CategoriaResponse> listarAtivas() {
    log.info("Listando categorias ativas");
    return categoriaService.listarAtivas();
  }

  @Override
  public CategoriaResponse buscarPorId(@PathVariable Long id) {
    log.info("Buscando categoria por id={}", id);
    return categoriaService.buscarPorId(id);
  }

  @Override
  public CategoriaResponse criar(@Valid @RequestBody CategoriaRequest request) {
    log.info("Criando categoria nome='{}'", request.nome());
    return categoriaService.criar(request);
  }

  @Override
  public CategoriaResponse atualizar(@PathVariable Long id,
      @Valid @RequestBody CategoriaRequest request) {
    log.info("Atualizando categoria id={} nome='{}'", id, request.nome());
    return categoriaService.atualizar(id, request);
  }

  @Override
  public void deletar(@PathVariable Long id) {
    log.info("Deletando categoria id={}", id);
    categoriaService.deletar(id);
  }
}