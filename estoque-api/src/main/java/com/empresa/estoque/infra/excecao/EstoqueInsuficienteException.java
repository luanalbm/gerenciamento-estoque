package com.empresa.estoque.infra.excecao;

public class EstoqueInsuficienteException extends RuntimeException {

  public EstoqueInsuficienteException(String mensagem) {
    super(mensagem);
  }
}
