package com.inova.register.configurations;

import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("Cadastre Aqui")
                        .version("1.0.0")
                        .description("API moderna para cadastro de pacientes e exames")
                        .contact(new Contact()
                                .name("Equipe Desenvolvimento")
                                .email("jorgecamposdevs@gmail.com")
                                .url("https://www.inova.com"))
                        .license(new License()
                                .name("Licença Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}
