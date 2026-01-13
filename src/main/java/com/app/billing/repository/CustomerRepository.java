package com.app.billing.repository;

import com.app.billing.entity.Customer;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class CustomerRepository {

    private final Map<Long, Customer> db = new HashMap<>();
    private long idCounter = 1;

    public Customer save(Customer customer) {
        customer.setId(idCounter++);
        db.put(customer.getId(), customer);
        return customer;
    }

    public List<Customer> findAll() {
        return new ArrayList<>(db.values());
    }

    public Customer findById(Long id) {
        return db.get(id);
    }
}
