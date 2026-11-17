package br.com.educacao.cadastro.de.veiculos;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "API de Cadastro de Veículos",
                version = "1.0",
                description = "API REST para cadastro e gerenciamento de veículos de uma pequena frota."
        )
)
public class OpenApiConfig {
}
