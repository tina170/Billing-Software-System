package com.app.billing.dto;

import java.util.Map;

public class InvoiceRequestDTO {
    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Map<Long, Integer> getProducts() {
        return products;
    }

    public void setProducts(Map<Long, Integer> products) {
        this.products = products;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public InvoiceRequestDTO(Long customerId, Map<Long, Integer> products, double discount) {
        this.customerId = customerId;
        this.products = products;
        this.discount = discount;
    }

    private Long customerId;
    private Map<Long, Integer> products;
    private double discount;


}
