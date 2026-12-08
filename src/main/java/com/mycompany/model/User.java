package com.mycompany.model;

public class User {
    private final String userId;
    private String name;
    private String email;
    private String passwordHash; // Enkapsulasi ketat: tidak ada getter
    private String role;         // BUYER, SELLER, ADMIN

    public User(String userId, String name, String email, String passwordHash, String role) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        // TODO: Validasi nama tidak boleh kosong
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        // TODO: Validasi format email
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public String getRole() {
        return role;
    }

    public boolean login(String rawPassword) {
        // TODO: Verifikasi hash password secara internal
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
