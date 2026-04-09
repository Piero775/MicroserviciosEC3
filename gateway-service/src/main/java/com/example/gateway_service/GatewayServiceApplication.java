package com.example.gateway_service;

import com.example.gateway_service.filter.JwtAuthenticationFilter;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GatewayServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayServiceApplication.class, args);
    }

    @Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder, JwtAuthenticationFilter jwtAuthFilter) {
        return builder.routes()
                // Ruta para ms-usuarios (sin filtro JWT para login/registro)
                .route("ms-usuarios", r -> r
                        .path("/api/auth/**")
                        .uri("http://localhost:8081"))

                // Ruta para ms-tareas (con filtro JWT)
                .route("ms-tareas", r -> r
                        .path("/api/tareas/**")
                        .filters(f -> f.filter(jwtAuthFilter))
                        .uri("http://localhost:8082"))

                // Ruta para ms-estadisticas (con filtro JWT)
                .route("ms-estadisticas", r -> r
                        .path("/api/estadisticas/**")
                        .filters(f -> f.filter(jwtAuthFilter))
                        .uri("http://localhost:8083"))

                .build();
    }
}