package com.mycompany.strategy;

public class PercentDiscount implements DiscountStrategy {
    private double percent; // Rentang valid: 0 - 100

    public PercentDiscount(double percent) {
        this.percent = percent;
    }

    public double getPercent() {
        return percent;
    }

    public void setPercent(double percent) {
        // TODO: Validasi rentang 0-100
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public double applyDiscount(double total) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getStrategyName() {
        return "PERCENT_DISCOUNT";
    }
}
