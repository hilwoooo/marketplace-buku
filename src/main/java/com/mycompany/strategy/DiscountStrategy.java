package com.mycompany.strategy;

public interface DiscountStrategy {
    double applyDiscount(double total);

    String getStrategyName();
}
