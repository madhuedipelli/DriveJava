package com.learning.part6.service;

import com.learning.part6.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public String fetchSample() {
        return "Part 6: " + productRepository.sampleData();
    }
}
