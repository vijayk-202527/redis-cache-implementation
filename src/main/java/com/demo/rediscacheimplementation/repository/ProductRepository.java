package com.demo.rediscacheimplementation.repository;

import com.demo.rediscacheimplementation.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}