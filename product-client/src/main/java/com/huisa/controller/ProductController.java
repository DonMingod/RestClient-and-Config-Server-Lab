package com.huisa.controller;

import com.huisa.dto.ProductClientRequest;
import com.huisa.dto.ProductClientResponse;
import com.huisa.service.ProductClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/client/products")
public class ProductController {

     private final ProductClientService productClient;

    @GetMapping
    public List<ProductClientResponse> getAll() {
        return productClient.getAll();
    }

    @GetMapping("/{id}")
    public ProductClientResponse getById(@PathVariable Long id) {
        return productClient.getById(id);
    }

    @PostMapping
    public ProductClientResponse create(@RequestBody ProductClientRequest request) {
        return productClient.create(request);
    }
    
}
