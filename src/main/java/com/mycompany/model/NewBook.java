package com.mycompany.model;

public class NewBook extends Product {
    private String publisher;

    public NewBook(String productId, String title, double basePrice, int stock,
                   User seller, String publisher) {
        super(productId, title, basePrice, stock, seller);
        this.publisher = publisher;
    }

    public String getPublisher() {
        return publisher;
    }

    @Override
    public double getFinalPrice() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getDescription() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
