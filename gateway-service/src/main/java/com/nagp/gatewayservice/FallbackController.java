package com.nagp.gatewayservice;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class FallbackController {

    @GetMapping("/fallback")
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public Map<String, String> fallback() {
        return Map.of(
            "status", "CIRCUIT_OPEN",
            "message", "Service temporarily unavailable — circuit breaker is open. Recovery in progress."
        );
    }

    @PostMapping("/fallback")
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public Map<String, String> fallbackPost() {
        return Map.of(
            "status", "CIRCUIT_OPEN",
            "message", "Service temporarily unavailable — circuit breaker is open. Recovery in progress."
        );
    }
}
