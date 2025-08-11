package com.example.demo;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication

public class ApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiGatewayApplication.class, args);
	}
	@Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("product-service", r -> r.path("/api/products/**")
                        .uri("http://localhost:1111"))
                .route("customer-service", r -> r.path("/api/customers/**")
                        .uri("http://localhost:2222"))
                .route("order-service", r -> r.path("/api/orders/**")
                        .uri("http://localhost:3333"))
                .route("movie-service", r -> r.path("/api/movies/**")
                		.filters(f->f.stripPrefix(1))
                        .uri("http://localhost:1010"))
                .route("booking-service", r -> r.path("/api/bookings/**")
                		.filters(f->f.stripPrefix(1))
                        .uri("http://localhost:2020"))
                .route("theater-service", r -> r.path("/api/theaters/**")
                        .uri("http://localhost:3030"))
                .build();
    }

}