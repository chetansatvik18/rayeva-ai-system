package com.rayeva.aisystem.ai;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CategoryAIService {

    public Map<String, String> generateCategory(String name, String description, String material) {

        Map<String, String> result = new HashMap<>();

        // Temporary logic (will replace with real AI later)

        if(material != null && material.toLowerCase().contains("bamboo")) {
            result.put("category", "Kitchenware");
            result.put("subCategory", "Food Containers");
            result.put("seoTags", "eco-friendly, bamboo container, reusable lunch box");
            result.put("filters", "plastic-free, biodegradable");
        }
        else {
            result.put("category", "Sustainable Products");
            result.put("subCategory", "Eco Friendly Items");
            result.put("seoTags", "eco, sustainable, reusable");
            result.put("filters", "environment-friendly");
        }

        return result;
    }
}