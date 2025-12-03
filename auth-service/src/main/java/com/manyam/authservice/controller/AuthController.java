package com.manyam.authservice.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.Map;

@RestController
public class AuthController {
    @PostMapping("/api/auth/login")
    public Map<String,String> login(@RequestBody Map<String,String> body) {
        // This is a stub: return a fake JWT token for demo
        return Map.of("token","eyJhbGciOi...FAKEJWT");
    }
}
