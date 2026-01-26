package co.istad.apigatewaydemo.route;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Route {

    @Bean
    public RouteLocator myRoute(RouteLocatorBuilder routeLocatorBuilder) {
        return routeLocatorBuilder.routes()
                .route("user-service", r -> r
                        .path("/users", "/users/**")
                        .filters(f -> f
                                .rewritePath("/users(?<segment>.*)", "/api/v1/users${segment}")
                                .addRequestHeader("X-Gateway-Source", "My-Gateway-App")
                                .circuitBreaker(config -> config
                                        .setName("userServiceCB")
                                        .setFallbackUri("forward:/fallback/user"))
                        )
                        .uri("http://localhost:8082")

                )
                .build();
    }
    
}
