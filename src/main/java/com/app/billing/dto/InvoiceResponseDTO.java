package com.app.billing.dto;

import com.app.billing.entity.Invoice;

public class InvoiceResponseDTO {
    public Invoice getInvoice() {
        return invoice;
    }

    public void setInvoice(Invoice invoice) {
        this.invoice = invoice;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    private Invoice invoice;
    private String message;

    public InvoiceResponseDTO(Invoice invoice, String message) {
        this.invoice = invoice;
        this.message = message;
    }

    // getters & setters
}
