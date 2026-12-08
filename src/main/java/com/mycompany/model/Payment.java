package com.mycompany.model;

import com.mycompany.capability.Cancellable;
import com.mycompany.exception.PaymentFailedException;

public abstract class Payment implements Cancellable {
    private final String paymentId;
    private Order order;
    private double amount;
    private String status; // PENDING, SUCCESS, FAILED, CANCELLED

    public Payment(String paymentId, Order order, double amount) {
        this.paymentId = paymentId;
        this.order = order;
        this.amount = amount;
        this.status = "PENDING";
    }

    public String getPaymentId() {
        return paymentId;
    }

    public Order getOrder() {
        return order;
    }

    public double getAmount() {
        return amount;
    }

    public String getStatus() {
        return status;
    }

    // Skenario Polimorfisme 2: proses berbeda per metode pembayaran
    public abstract void process() throws PaymentFailedException;

    @Override
    public void cancel() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
