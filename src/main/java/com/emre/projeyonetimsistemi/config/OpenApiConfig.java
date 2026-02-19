package com.emre.projeyonetimsistemi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI defaultOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Proje Yönetim Sistemi API")
                        .description("React Frontend için hazırlanmış Backend servis dokümantasyonu.")
                        .version("1.0"));
    }
}