package co.istad.apigatewaydemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
public class FallbackController {

    @GetMapping("/fallback/user")
    public Mono<String> userFallback() {
        return Mono.just("The User Service is currently experiencing an issue. Please try again! :(");
    }

}
