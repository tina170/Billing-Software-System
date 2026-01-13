package com.app.billing.service;

import com.app.billing.dto.InvoiceRequestDTO;
import com.app.billing.entity.*;
import com.app.billing.exception.*;
import com.app.billing.repository.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;

@Service
public class InvoiceService {

    private final ProductRepository productRepo;
    private final CustomerRepository customerRepo;
    private final InvoiceRepository invoiceRepo;

    public InvoiceService(ProductRepository p, CustomerRepository c, InvoiceRepository i) {
        this.productRepo = p;
        this.customerRepo = c;
        this.invoiceRepo = i;
    }

    public Invoice generateInvoice(InvoiceRequestDTO dto) {

        Customer customer = customerRepo.findById(dto.getCustomerId());
        if (customer == null)
            throw new ResourceNotFoundException("Customer not found");

        List<InvoiceItem> items = new ArrayList<>();
        double total = 0, tax = 0;

        for (Map.Entry<Long, Integer> entry : dto.getProducts().entrySet()) {

            Product product = productRepo.findById(entry.getKey());
            if (product == null)
                throw new ResourceNotFoundException("Product not found");

            product.setStockQuantity(product.getStockQuantity() - entry.getValue());

            double price = product.getPrice() * entry.getValue();
            double gst = price * product.getGstPercentage() / 100;

            InvoiceItem item = new InvoiceItem();
            item.setProduct(product);
            item.setQuantity(entry.getValue());
            item.setPrice(price);
            item.setTaxAmount(gst);
            item.setTotal(price + gst);

            items.add(item);

            total += price;
            tax += gst;
        }

        Invoice invoice = new Invoice();
        invoice.setInvoiceDate(LocalDate.now());
        invoice.setCustomer(customer);
        invoice.setItems(items);
        invoice.setTotalAmount(total);
        invoice.setTotalTax(tax);
        invoice.setDiscount(dto.getDiscount());
        invoice.setFinalAmount(total + tax - dto.getDiscount());

        return invoiceRepo.save(invoice);
    }

    public List<Invoice> getAll() {
        return invoiceRepo.findAll();
    }

    public Invoice getById(Long id) {
        Invoice i = invoiceRepo.findById(id);
        if (i == null) throw new ResourceNotFoundException("Invoice not found");
        return i;
    }
}
