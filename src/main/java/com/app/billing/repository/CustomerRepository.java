package com.app.billing.repository;

import com.app.billing.entity.Customer;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class CustomerRepository {

    private final Map<Long, Customer> db = new HashMap<>();
    private long idCounter = 1;

    private final JdbcTemplate jdbcTemplate;
    public CustomerRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Customer save(Customer customer) {

//        customer.setId(idCounter++);
//        db.put(customer.getId(), customer);

        jdbcTemplate.update("Insert into customer(name, phone, email, address) values(?,?,?,?)", customer.getName(),customer.getPhone(), customer.getEmail(), customer.getAddress());
        return customer;
    }

    public List<Customer> findAll() {
        RowMapper<Customer> inventoryRowMapper = (rs, rwNum) -> {
            Customer c = new Customer();
            c.setId(rs.getLong(1));
            c.setName(rs.getString(2));
            c.setEmail(rs.getString(3));
            c.setPhone(rs.getString(4));
            c.setAddress(rs.getString(5));
            return c;
        };
//        return jdbcTemplate.query("SELECT * FROM inventory", inventoryRowMapper);
        return jdbcTemplate.query("Select * from customer", inventoryRowMapper);
    }

    public Customer findById(Long id) {
        RowMapper<Customer> inventoryRowMapper = (rs, rwNum) -> {
            Customer c = new Customer();
            c.setId(rs.getLong(1));
            c.setName(rs.getString(2));
            c.setPhone(rs.getString(3));
            c.setEmail(rs.getString(4));
            c.setAddress(rs.getString(5));
            return c;
        };

        return jdbcTemplate.queryForObject(
                "SELECT * FROM customer WHERE id = ?", inventoryRowMapper, id);

    }
}
