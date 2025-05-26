package com.projects.productsservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class ProductController {
    @GetMapping("/get-products")
    public List<String> getProducts() {
        return List.of("Apple", "Banana", "Orange");
    }
}
