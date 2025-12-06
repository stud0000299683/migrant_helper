package ru.utmn.chamortsev.migranthelper.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI migrantHelperOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Migrant Helper API")
                        .description("API для системы помощи мигрантам - генерация дорожных карт")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("Поддержка")
                                .email("support@migranthelper.utmn.ru")
                                .url("https://migranthelper.utmn.ru")));
    }
}