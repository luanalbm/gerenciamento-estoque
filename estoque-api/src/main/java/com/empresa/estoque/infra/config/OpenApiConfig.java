package com.empresa.estoque.infra.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

  @Bean
  public OpenAPI openAPI() {
    return new OpenAPI()
        .info(new Info()
            .title("API de Gerenciamento de Estoque")
            .description(
                "API REST para gerenciamento de categorias, produtos e movimentações de estoque")
            .version("1.0.0"));
  }
}
