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
                .route("ToDoList", r -> r
                        .path("/auth/**")
                        .filters(f -> f
                                .rewritePath("/auth(?<segment>.*)", "/api/v1/auth${segment}")
                                .tokenRelay())
                        .uri("http://localhost:8082")
                )
                .build();
    }

    // route for auth
//    @Bean
//    public RouteLocator authAnUserRoutes(RouteLocatorBuilder builder){
//        return builder.routes()
//                .route("ToDoList", r -> r
//                        .path("/auth/**")
//                        .filters(f -> f
//                                .rewritePath("/auth(?<segment>.*)", "/api/v1/auth${segment}"))
//                        .uri("http://localhost:8082")
//                )
//                // 2. PROTECTED ROUTES: Requires the JWT Access Token
//                .route("ToDoList", r -> r
//                        .path("/user/**")
//                        .filters(f -> f
//                                .rewritePath("/user(?<segment>.*)", "/api/v1/user${segment}")
//                                .filter(new JwtAuthenticationFilter()) // Custom Filter to check the token
//                        )
//                        .uri("http://localhost:8082"))
//                .build();
//    }
}
