package com.empresa.estoque.infra.handler;

import com.empresa.estoque.infra.excecao.EstoqueInsuficienteException;
import com.empresa.estoque.infra.excecao.NegocioException;
import com.empresa.estoque.infra.excecao.RecursoNaoEncontradoException;
import java.util.Map;
import java.util.stream.Collectors;
import lombok.extern.slf4j.Slf4j;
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

  @ExceptionHandler(RecursoNaoEncontradoException.class)
  /**
   * Trata exceções quando um recurso não é encontrado e retorna ProblemDetail 404.
   *
   * @param ex exceção ocorrida
   * @return ProblemDetail com detalhes do erro
   */
  public ProblemDetail handleNaoEncontrado(RecursoNaoEncontradoException ex) {
    log.warn("Recurso não encontrado: {}", ex.getMessage(), ex);
    ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
    problem.setTitle("Recurso não encontrado");
    problem.setDetail(ex.getMessage());
    return problem;
  }

  @ExceptionHandler(NegocioException.class)
  /**
   * Trata erros de negócio e retorna ProblemDetail 409.
   *
   * @param ex exceção de negócio
   * @return ProblemDetail com detalhes do erro
   */
  public ProblemDetail handleNegocio(NegocioException ex) {
    log.warn("Erro de negócio: {}", ex.getMessage(), ex);
    ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.CONFLICT);
    problem.setTitle("Erro de negócio");
    problem.setDetail(ex.getMessage());
    return problem;
  }

  @ExceptionHandler(EstoqueInsuficienteException.class)
  /**
   * Trata exceções de estoque insuficiente e retorna ProblemDetail 422.
   *
   * @param ex exceção de estoque insuficiente
   * @return ProblemDetail com detalhes do erro
   */
  public ProblemDetail handleEstoqueInsuficiente(EstoqueInsuficienteException ex) {
    log.warn("Estoque insuficiente: {}", ex.getMessage(), ex);
    ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.UNPROCESSABLE_ENTITY);
    problem.setTitle("Estoque insuficiente");
    problem.setDetail(ex.getMessage());
    return problem;
  }

  @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
  /**
   * Trata conflitos de concorrência (optimistic lock) e retorna ProblemDetail 409.
   *
   * @param ex exceção de concorrência
   * @return ProblemDetail com detalhes do erro
   */
  public ProblemDetail handleConflitoConcorrencia(ObjectOptimisticLockingFailureException ex) {
    log.error("Conflito de concorrência: {}", ex.getMessage(), ex);
    ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.CONFLICT);
    problem.setTitle("Conflito de concorrência");
    problem.setDetail("O recurso foi modificado por outro processo. Tente novamente.");
    return problem;
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  /**
   * Trata erros de validação de argumentos (Bean Validation) e retorna ProblemDetail 422
   * com o mapa de campos inválidos.
   *
   * @param ex exceção de validação
   * @return ProblemDetail com detalhes e campos inválidos
   */
  public ProblemDetail handleValidacao(MethodArgumentNotValidException ex) {
    log.warn("Erro de validação: {}", ex.getMessage(), ex);
    Map<String, String> campos = ex.getBindingResult().getFieldErrors().stream()
        .collect(
            Collectors.toMap(FieldError::getField, FieldError::getDefaultMessage, (a, b) -> a));
    ProblemDetail problem = ProblemDetail.forStatus(HttpStatus.UNPROCESSABLE_ENTITY);
    problem.setTitle("Erro de validação");
    problem.setDetail("Um ou mais campos possuem valores inválidos");
    problem.setProperty("campos", campos);
    return problem;
  }
}
