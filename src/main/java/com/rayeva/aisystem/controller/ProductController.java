package com.rayeva.aisystem.controller;

import com.rayeva.aisystem.dto.ProductRequest;
import com.rayeva.aisystem.model.Product;
import com.rayeva.aisystem.service.ProductService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/test-product")
    public Product testProduct() {

        ProductRequest request = new ProductRequest();
        request.setName("Bamboo Lunch Box");
        request.setDescription("Eco friendly reusable lunch box");
        request.setMaterial("bamboo");

        return productService.createProduct(request);
    }
}