package com.mycompany.model;

public class UsedBook extends Product {
    private String condition; // BAIK, CUKUP, LAYAK

    public UsedBook(String productId, String title, double basePrice, int stock,
                    User seller, String condition) {
        super(productId, title, basePrice, stock, seller);
        this.condition = condition;
    }

    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        // TODO: Validasi hanya BAIK, CUKUP, atau LAYAK
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public double getFinalPrice() {
        // TODO: Sesuaikan harga dengan kondisi buku
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getDescription() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
