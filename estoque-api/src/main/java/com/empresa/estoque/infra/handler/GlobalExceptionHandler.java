package com.empresa.estoque.infra.handler;

import com.empresa.estoque.infra.excecao.EstoqueInsuficienteException;
import com.empresa.estoque.infra.excecao.NegocioException;
import com.empresa.estoque.infra.excecao.RecursoNaoEncontradoException;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

  private static @NonNull Map<String, String> getCamposInvalidosPorException(
      MethodArgumentNotValidException ex) {
    Map<String, String> erros = new HashMap<>();

    for (FieldError error : ex.getBindingResult().getFieldErrors()) {
      erros.putIfAbsent(error.getField(), error.getDefaultMessage());
    }

    return erros;
  }

  private static ProblemDetail getProblemDetail(HttpStatus httpStatus,
      String titulo, String detail, Map<String, String> campos) {
    ProblemDetail problem = ProblemDetail.forStatus(httpStatus);
    problem.setTitle(titulo);
    problem.setType(URI.create("excecoes-api-gestao-estoque"));
    problem.setDetail(detail);
    if (campos != null) {
      problem.setProperty("campos", campos);
    }
    return problem;
  }

  /**
   * Trata exceções quando um recurso não é encontrado e retorna ProblemDetail 404.
   *
   * @param ex exceção ocorrida
   * @return ProblemDetail com detalhes do erro
   */
  @ExceptionHandler(RecursoNaoEncontradoException.class)
  public ProblemDetail handleNaoEncontrado(RecursoNaoEncontradoException ex) {
    log.warn("Recurso não encontrado: {}", ex.getMessage(), ex);
    return getProblemDetail(HttpStatus.NOT_FOUND, "Recurso não encontrado", ex.getMessage(), null);
  }

  /**
   * Trata erros de negócio e retorna ProblemDetail 409.
   *
   * @param ex exceção de negócio
   * @return ProblemDetail com detalhes do erro
   */
  @ExceptionHandler(NegocioException.class)
  public ProblemDetail handleNegocio(NegocioException ex) {
    log.warn("Erro de negócio: {}", ex.getMessage(), ex);
    return getProblemDetail(HttpStatus.CONFLICT, "Erro de negócio",
        ex.getMessage(), null);
  }

  /**
   * Trata exceções de estoque insuficiente e retorna ProblemDetail 422.
   *
   * @param ex exceção de estoque insuficiente
   * @return ProblemDetail com detalhes do erro
   */
  @ExceptionHandler(EstoqueInsuficienteException.class)
  public ProblemDetail handleEstoqueInsuficiente(EstoqueInsuficienteException ex) {
    log.warn("Estoque insuficiente: {}", ex.getMessage(), ex);
    return getProblemDetail(HttpStatus.UNPROCESSABLE_ENTITY, "Estoque insuficiente",
        ex.getMessage(), null);
  }

  /**
   * Trata conflitos de concorrência (optimistic lock) e retorna ProblemDetail 409.
   *
   * @param ex exceção de concorrência
   * @return ProblemDetail com detalhes do erro
   */
  @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
  public ProblemDetail handleConflitoConcorrencia(ObjectOptimisticLockingFailureException ex) {
    log.error("Conflito de concorrência: {}", ex.getMessage(), ex);
    return getProblemDetail(HttpStatus.CONFLICT, "Conflito de concorrência",
        "O recurso foi modificado por outro processo. Tente novamente.", null);
  }

  /**
   * Trata erros de validação de argumentos (Bean Validation) e retorna ProblemDetail 422 com o mapa
   * de campos inválidos.
   *
   * @param ex exceção de validação
   * @return ProblemDetail com detalhes e campos inválidos
   */
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ProblemDetail handleValidacao(MethodArgumentNotValidException ex) {
    log.warn("Erro de validação: {}", ex.getMessage(), ex);
    Map<String, String> campos = getCamposInvalidosPorException(ex);
    return getProblemDetail(HttpStatus.UNPROCESSABLE_ENTITY, "Erro de validação",
        "Um ou mais campos possuem valores inválidos", campos);
  }
}
