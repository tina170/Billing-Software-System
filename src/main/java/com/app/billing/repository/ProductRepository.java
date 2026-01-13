package com.app.billing.repository;

import com.app.billing.entity.Product;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class ProductRepository {

    private final Map<Long, Product> db = new HashMap<>();
    private long idCounter = 1;

    public Product save(Product product) {
        product.setId(idCounter++);
        db.put(product.getId(), product);
        return product;
    }

    public List<Product> findAll() {
        return new ArrayList<>(db.values());
    }

    public Product findById(Long id) {
        return db.get(id);
    }

    public void delete(Long id) {
        db.remove(id);
    }
}
