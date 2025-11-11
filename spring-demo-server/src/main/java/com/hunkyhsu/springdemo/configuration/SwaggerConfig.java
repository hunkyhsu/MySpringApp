package com.hunkyhsu.springdemo.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * A Configuration For Knife4j.
 */
@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI().info(
                new Info()
                        .title("Spring Demo Application API")
                        .description("A simple spring boot application")
                        .version("v1.0.0")
                        .contact(new Contact().name("HunkyHsu")));
    }
}
