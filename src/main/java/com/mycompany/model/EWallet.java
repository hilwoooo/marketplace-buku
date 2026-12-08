package com.mycompany.model;

import com.mycompany.exception.PaymentFailedException;

public class EWallet extends Payment {
    private String walletProvider;
    private String phoneNumber;

    public EWallet(String paymentId, Order order, double amount,
                   String walletProvider, String phoneNumber) {
        super(paymentId, order, amount);
        this.walletProvider = walletProvider;
        this.phoneNumber = phoneNumber;
    }

    public String getWalletProvider() {
        return walletProvider;
    }

    @Override
    public void process() throws PaymentFailedException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
