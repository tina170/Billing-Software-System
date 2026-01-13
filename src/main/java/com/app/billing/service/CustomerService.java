package com.app.billing.service;

import com.app.billing.entity.Customer;
import com.app.billing.exception.ResourceNotFoundException;
import com.app.billing.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    public Customer add(Customer c) {
        return repo.save(c);
    }

    public List<Customer> getAll() {
        return repo.findAll();
    }

    public Customer getById(Long id) {
        Customer c = repo.findById(id);
        if (c == null) throw new ResourceNotFoundException("Customer not found");
        return c;
    }
}
