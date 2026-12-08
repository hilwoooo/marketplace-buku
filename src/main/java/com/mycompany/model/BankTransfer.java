package com.mycompany.model;

import com.mycompany.exception.PaymentFailedException;

public class BankTransfer extends Payment {
    private String bankName;
    private String accountNumber;

    public BankTransfer(String paymentId, Order order, double amount,
                        String bankName, String accountNumber) {
        super(paymentId, order, amount);
        this.bankName = bankName;
        this.accountNumber = accountNumber;
    }

    public String getBankName() {
        return bankName;
    }

    @Override
    public void process() throws PaymentFailedException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
