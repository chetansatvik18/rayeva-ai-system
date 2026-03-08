package com.rayeva.aisystem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private String material;

    private String category;
    private String subCategory;

    private String seoTags;
    private String sustainabilityFilters;

    public Product() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSubCategory() {
        return subCategory;
    }

    public void setSubCategory(String subCategory) {
        this.subCategory = subCategory;
    }

    public String getSeoTags() {
        return seoTags;
    }

    public void setSeoTags(String seoTags) {
        this.seoTags = seoTags;
    }

    public String getSustainabilityFilters() {
        return sustainabilityFilters;
    }

    public void setSustainabilityFilters(String sustainabilityFilters) {
        this.sustainabilityFilters = sustainabilityFilters;
    }
}