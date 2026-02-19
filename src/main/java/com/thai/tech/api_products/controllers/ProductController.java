package com.thai.tech.api_products.controllers;

import com.thai.tech.api_products.model.Product;
import com.thai.tech.api_products.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/products")
public class ProductController {
    ProductRepository productRepository;

    public  ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @PostMapping
   public Product saveProduct(@RequestBody  Product product) {
        productRepository.save(product);
       return product;
   }
   @GetMapping("/{id}")
    public Product getById(@PathVariable("id") UUID id) {
       return  productRepository.findById(id).orElse(null);

   }
}
