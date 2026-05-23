package com.nitchcorp.dem.application.controllers;

import com.nitchcorp.dem.application.dtos.requests.ProductRequest;
import com.nitchcorp.dem.application.dtos.responses.ProductResponse;
import com.nitchcorp.dem.infrastructure.services.ProductService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@AllArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody ProductRequest productRequest) {
        return ResponseEntity.ok(productService.createProduct(productRequest));
    }



    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @PutMapping("/{trackingId}")
    public ResponseEntity<ProductResponse> updateProduct(@Valid @RequestBody ProductRequest productRequest, @PathVariable String trackingId) {
        return ResponseEntity.ok(productService.updateProduct(productRequest, trackingId));
    }
}
