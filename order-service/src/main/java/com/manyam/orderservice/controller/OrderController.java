package com.manyam.orderservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
public class OrderController {
    @GetMapping("/api/orders")
    public List<Map<String,Object>> list() {
        return List.of(
            Map.of("id",1001,"productId",1,"quantity",2,"status","PLACED"),
            Map.of("id",1002,"productId",2,"quantity",1,"status","SHIPPED")
        );
    }
}
