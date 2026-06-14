package ua.opnu.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("REST API системи оренди спортивного інвентарю")
                        .version("1.0.0")
                        .description("REST API для управління клієнтами, локаціями, інвентарем та процесом оренди.")
                        .contact(new Contact()
                                .name("Кафедра комп'ютерних систем ОНПУ Студент AI-241 Лицар Федір")
                                .email("9093596@stud.op.edu.ua")
                                .url("https://op.edu.ua"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://springdoc.org")));
    }
}