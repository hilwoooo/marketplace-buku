package com.mycompany.model;

import com.mycompany.exception.OutOfStockException;

public abstract class Product {
    protected final String productId;
    protected String title;
    protected double basePrice;
    private int stock;
    private User seller;

    public Product(String productId, String title, double basePrice, int stock, User seller) {
        this.productId = productId;
        this.title = title;
        this.basePrice = basePrice;
        this.stock = stock;
        this.seller = seller;
    }

    public String getProductId() {
        return productId;
    }

    public String getTitle() {
        return title;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        // TODO: Validasi harga harus lebih dari 0
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public int getStock() {
        return stock;
    }

    public User getSeller() {
        return seller;
    }

    public void reduceStock(int qty) throws OutOfStockException {
        // TODO: Lempar OutOfStockException jika qty melebihi stok
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void restoreStock(int qty) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    // Skenario Polimorfisme 1: harga akhir berbeda per jenis buku
    public abstract double getFinalPrice();

    public abstract String getDescription();
}
