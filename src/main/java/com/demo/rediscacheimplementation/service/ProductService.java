package com.demo.rediscacheimplementation.service;


import com.demo.rediscacheimplementation.dto.ProductDTO;
import com.demo.rediscacheimplementation.entity.Product;
import com.demo.rediscacheimplementation.exception.ResourceNotFoundException;
import com.demo.rediscacheimplementation.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository repository;

    // CREATE PRODUCT

    public ProductDTO create(ProductDTO dto) {

        Product product = Product.builder()
                .name(dto.getName())
                .category(dto.getCategory())
                .price(dto.getPrice())
                .quantity(dto.getQuantity())
                .build();

        Product saved = repository.save(product);

        return mapToDTO(saved);
    }

    // GET BY ID WITH CACHE

    @Cacheable(value = "products", key = "#id")
    public ProductDTO getById(Long id) {

        simulateSlowService();

        Product product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        return mapToDTO(product);
    }

    // GET ALL
    @Cacheable(value = "products")
    public List<ProductDTO> getAll() {

        return repository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }


    // UPDATE + CACHE UPDATE

    @CachePut(value = "products", key = "#id")
    public ProductDTO update(Long id, ProductDTO dto) {

        Product product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        product.setName(dto.getName());
        product.setCategory(dto.getCategory());
        product.setPrice(dto.getPrice());
        product.setQuantity(dto.getQuantity());

        Product updated = repository.save(product);

        return mapToDTO(updated);
    }

    // DELETE + CACHE EVICT

    @CacheEvict(value = "products", key = "#id")
    public void delete(Long id) {

        Product product = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found"));

        repository.delete(product);
    }

    // DTO MAPPER

    private ProductDTO mapToDTO(Product product) {

        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .category(product.getCategory())
                .price(product.getPrice())
                .quantity(product.getQuantity())
                .build();
    }

    // SIMULATE SLOW DB

    private void simulateSlowService() {

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

}