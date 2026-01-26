//package co.istad.apigatewaydemo.route;
//
//import org.springframework.cloud.gateway.filter.GatewayFilter;
//import org.springframework.cloud.gateway.filter.GatewayFilterChain;
//import org.springframework.http.HttpStatus;
//import org.springframework.web.server.ServerWebExchange;
//import reactor.core.publisher.Mono;
//
//public class JwtAuthenticationFilter implements GatewayFilter {
//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
//        String authHeader = exchange.getRequest().getHeaders().getFirst("Authorization");
//
//        // 1. Check if token exists
//        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
//            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
//            return exchange.getResponse().setComplete();
//        }
//
//        String token = authHeader.substring(7);
//
//        try {
//            // 2. VALIDATION LOGIC
//            // In a real app, use a library like JJWT:
//            // Jwts.parserBuilder().setSigningKey(secretKey).build().parseClaimsJws(token);
//
//            // 3. Extract Info (For example, extract "sub" and "scope" from your JWT)
//            // Then inject them into headers so the Backend can see who is calling
//            exchange.mutate().request(r -> r
//                    .header("X-Auth-User", "admin@gmail.com")
//                    .header("X-Auth-Roles", "ROLE_ADMIN")
//            ).build();
//
//        } catch (Exception e) {
//            exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
//            return exchange.getResponse().setComplete();
//        }
//
//        return chain.filter(exchange);
//    }
//}
