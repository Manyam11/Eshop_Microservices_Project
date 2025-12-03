package com.manyam.productservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
public class ProductController {
    @GetMapping("/api/products")
    public List<Map<String,Object>> list() {
        return List.of(
            Map.of("id",1,"name","Sample Product A","price",199.0),
            Map.of("id",2,"name","Sample Product B","price",299.0)
        );
    }
}
