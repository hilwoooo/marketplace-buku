package com.mycompany.model;

public class OrderItem {
    private final Product product;
    private int quantity;
    private final double unitPrice; // Harga dikunci saat pesanan dibuat

    public OrderItem(Product product, int quantity, double unitPrice) {
        this.product = product;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public double getSubtotal() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
