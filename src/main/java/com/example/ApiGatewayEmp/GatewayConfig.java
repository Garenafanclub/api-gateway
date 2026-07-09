package com.example.ApiGatewayEmp;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()

                // Route 1 — Employee Management Service
                .route("employee-management-service", r -> r
                        .path("/api/v1/auth/**", "/api/v1/employees/**")
                        .uri("http://localhost:8081"))

                // Route 2 — Notification Service
                .route("notification-service", r -> r
                        .path("/api/v1/notifications/**")
                        .uri("http://localhost:8083"))

                .build();
    }
}
