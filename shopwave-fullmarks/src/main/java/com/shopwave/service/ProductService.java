
package com.shopwave.service;

import com.shopwave.model.Product;
import com.shopwave.repository.ProductRepository;
import com.shopwave.exception.ProductNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product create(Product p) {
        return repo.save(p);
    }

    public List<Product> getAll() {
        return repo.findAll();
    }

    public Product getById(Long id) {
        return repo.findById(id)
            .orElseThrow(() -> new ProductNotFoundException("Product not found"));
    }
}
