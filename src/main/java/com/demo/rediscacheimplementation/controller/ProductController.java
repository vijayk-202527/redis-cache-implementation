package com.demo.rediscacheimplementation.controller;


import com.demo.rediscacheimplementation.dto.ProductDTO;
import com.demo.rediscacheimplementation.entity.Product;
import com.demo.rediscacheimplementation.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    // CREATE

    @PostMapping
    public ProductDTO
    create(@RequestBody ProductDTO dto) {
        return service.create(dto);
    }

    // GET BY ID

    @GetMapping("/{id}")
    public ProductDTO getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<ProductDTO> getAllProducts() {
               return service.getAll();
    }

    /*
    =========================
    UPDATE PRODUCT
    =========================
    */

    @PutMapping("/{id}")
    public ProductDTO updateProduct(
            @PathVariable Long id,
            @RequestBody ProductDTO request
    ) {

              return   service.update(id, request);
    }

    /*
    =========================
    DELETE PRODUCT
    =========================
    */

    @DeleteMapping("/{id}")
    public String deleteProduct(
            @PathVariable Long id
    ) {

        service.delete(id);
        return "Product Deleted Successfully";

    }
    }