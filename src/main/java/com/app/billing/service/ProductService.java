package com.app.billing.service;

import com.app.billing.entity.Product;
import com.app.billing.exception.ResourceNotFoundException;
import com.app.billing.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public Product addProduct(Product p) {
        return repo.save(p);
    }

    public List<Product> getAll() {
        return repo.findAll();
    }

    public Product getById(Long id) {
        Product p = repo.findById(id);
        if (p == null) throw new ResourceNotFoundException("Product not found");
        return p;
    }

    public Product update(Long id, Product p) {
        Product existing = getById(id);
        existing.setPrice(p.getPrice());
        existing.setStockQuantity(p.getStockQuantity());
        return existing;
    }

    public void delete(Long id) {
        getById(id);
        repo.delete(id);
    }
}
