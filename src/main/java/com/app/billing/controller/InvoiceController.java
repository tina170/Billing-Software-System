package com.app.billing.controller;

import com.app.billing.dto.InvoiceRequestDTO;
import com.app.billing.entity.Invoice;
import com.app.billing.service.InvoiceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/invoices")
public class InvoiceController {

    private final InvoiceService service;

    public InvoiceController(InvoiceService service) {
        this.service = service;
    }

    @PostMapping
    public Invoice generate(@RequestBody InvoiceRequestDTO dto) {
        return service.generateInvoice(dto);
    }

    @GetMapping
    public List<Invoice> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Invoice get(@PathVariable Long id) {
        return service.getById(id);
    }
}
