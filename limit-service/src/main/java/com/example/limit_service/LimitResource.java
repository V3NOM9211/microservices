package com.example.limit_service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LimitResource {

    private final Configuration config;

    public LimitResource(Configuration config) {
        this.config = config;
    }

    @GetMapping("/limit")
    public ResponseEntity<Configuration> getLimits() {
        return ResponseEntity.ok(config);
    }
}
