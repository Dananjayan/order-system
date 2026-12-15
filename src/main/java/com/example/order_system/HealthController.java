package com.example.order_system;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/health")
    public String health() {
        return "Order system is running";

    }
    @GetMapping("/info")
    public java.util.Map<String, String> info() {
        return java.util.Map.of("app", "order-system", "version", "0.1");
    }
}