package com.rayeva.aisystem.service;

import com.rayeva.aisystem.ai.CategoryAIService;
import com.rayeva.aisystem.dto.ProductRequest;
import com.rayeva.aisystem.model.Product;
import com.rayeva.aisystem.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryAIService categoryAIService;

    public ProductService(ProductRepository productRepository, CategoryAIService categoryAIService) {
        this.productRepository = productRepository;
        this.categoryAIService = categoryAIService;
    }

    public Product createProduct(ProductRequest request) {

        Product product = new Product();

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setMaterial(request.getMaterial());

        var aiResult = categoryAIService.generateCategory(
                request.getName(),
                request.getDescription(),
                request.getMaterial()
        );

        product.setCategory(aiResult.get("category"));
        product.setSubCategory(aiResult.get("subCategory"));
        product.setSeoTags(aiResult.get("seoTags"));
        product.setSustainabilityFilters(aiResult.get("filters"));

        return productRepository.save(product);
    }
}