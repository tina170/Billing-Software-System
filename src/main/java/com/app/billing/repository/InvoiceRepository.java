package com.app.billing.repository;

import com.app.billing.entity.Invoice;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class InvoiceRepository {

    private final Map<Long, Invoice> db = new HashMap<>();
    private long invoiceCounter = 1001;

    public Invoice save(Invoice invoice) {
        invoice.setInvoiceId(invoiceCounter++);
        db.put(invoice.getInvoiceId(), invoice);
        return invoice;
    }

    public List<Invoice> findAll() {
        return new ArrayList<>(db.values());
    }

    public Invoice findById(Long id) {
        return db.get(id);
    }
}
