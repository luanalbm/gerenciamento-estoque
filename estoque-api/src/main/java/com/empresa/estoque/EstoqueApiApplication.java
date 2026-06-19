package com.empresa.estoque;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(title = "Gerenciamento de Estoque", version = "1", description = "APIs desenvolvidas para gerenciamento de estoque."))
public class EstoqueApiApplication {

  public static void main(String[] args) {
    SpringApplication.run(EstoqueApiApplication.class, args);
  }

}
