package com.example.order.controller;

import com.example.order.dto.ProductRequestDto;
import com.example.order.entity.Product;
import com.example.order.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/products")
public class ProductController {

    @Autowired
    ProductService productService;

    @PostMapping
    public Product addProduct( @Valid @RequestBody ProductRequestDto dto) {

        return productService.addProduct(dto);
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequestDto dto) {

        return productService.updateProduct(id, dto);
    }

    @GetMapping
    public List<Product> getProducts() {

        return productService.getAllProducts();
    }

    @PutMapping("/disable/{id}")
    public Product disableProduct(@PathVariable Long id) {

        return productService.disableProduct(id);
    }
}