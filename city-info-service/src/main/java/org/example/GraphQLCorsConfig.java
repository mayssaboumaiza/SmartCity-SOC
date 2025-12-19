package org.example;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.graphql.server.WebGraphQlInterceptor;
import org.springframework.graphql.server.WebGraphQlRequest;
import org.springframework.graphql.server.WebGraphQlResponse;
import org.springframework.http.HttpHeaders;
import reactor.core.publisher.Mono;

@Configuration
public class GraphQLCorsConfig {

    @Bean
    public WebGraphQlInterceptor corsInterceptor() {
        return new WebGraphQlInterceptor() {
            @Override
            public Mono<WebGraphQlResponse> intercept(WebGraphQlRequest request, Chain chain) {
                // Cette méthode est appelée pour CHAQUE requête GraphQL
                return chain.next(request).map(response -> {
                    // Manipuler la réponse pour ajouter les headers CORS
                    response.getResponseHeaders().add(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, "*");
                    response.getResponseHeaders().add(HttpHeaders.ACCESS_CONTROL_ALLOW_METHODS, "POST, OPTIONS");
                    response.getResponseHeaders().add(HttpHeaders.ACCESS_CONTROL_ALLOW_HEADERS, "*");
                    return response;
                });
            }
        };
    }
}