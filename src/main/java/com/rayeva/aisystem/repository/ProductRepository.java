package com.rayeva.aisystem.repository;

import com.rayeva.aisystem.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}