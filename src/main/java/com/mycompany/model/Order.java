package com.mycompany.model;

import com.mycompany.capability.Cancellable;
import com.mycompany.exception.OutOfStockException;
import com.mycompany.strategy.DiscountStrategy;
import java.util.ArrayList;
import java.util.List;

public class Order implements Cancellable {
    private final String orderId;
    private User buyer;
    private final List<OrderItem> items; // Relasi Composition
    private String status;               // PENDING, PAID, CANCELLED
    private DiscountStrategy discountStrategy;

    public Order(String orderId, User buyer, DiscountStrategy discountStrategy) {
        this.orderId = orderId;
        this.buyer = buyer;
        this.items = new ArrayList<>();
        this.status = "PENDING";
        this.discountStrategy = discountStrategy;
    }

    public String getOrderId() {
        return orderId;
    }

    public User getBuyer() {
        return buyer;
    }

    public String getStatus() {
        return status;
    }

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public void addItem(Product product, int quantity) throws OutOfStockException {
        // TODO: Kurangi stok, buat OrderItem dengan harga saat itu
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    // Skenario Polimorfisme 3: diskon dihitung lewat tipe interface
    public double calculateTotal() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void markPaid() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    // Skenario Polimorfisme 4: pembatalan lewat kontrak Cancellable
    @Override
    public void cancel() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
