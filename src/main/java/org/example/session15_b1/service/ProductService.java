package org.example.session15_b1.service;

import org.example.session15_b1.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    public List<Product> filterProduct(String category, Double maxPrice) {
        return productRepository.findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(category, maxPrice, 0);
    }
}
