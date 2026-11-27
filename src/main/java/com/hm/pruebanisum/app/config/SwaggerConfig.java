package com.hm.pruebanisum.app.config;

import com.hm.pruebanisum.app.controller.AppController;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public GroupedOpenApi productApi() {
        return GroupedOpenApi.builder()
                .group("default")
                .packagesToScan(AppController.class.getPackageName())
                .build();
    }

}
