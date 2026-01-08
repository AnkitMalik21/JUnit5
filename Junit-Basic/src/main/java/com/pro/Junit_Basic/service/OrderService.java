package com.pro.Junit_Basic.service;

public class OrderService {

    private static final double TAX_RATE = 0.10;
    private static final double DISCOUNT_THRESHOLD = 100.0;
    private static final double DISCOUNT_RATE = 0.15;

    public double calculateTotal(double price,int quantity){
        if(price<0)
            throw new IllegalArgumentException("Price cannot be negative");

        if(quantity<=0)
            throw new IllegalArgumentException("Quantity must be positive");

        double subtotal = price * quantity;
        double discount = 0.0;

        //Apply discount for orders above threshold
        if(subtotal >= DISCOUNT_THRESHOLD)
            discount = subtotal * DISCOUNT_RATE;

        double afterDiscount = subtotal - discount;
        double tax = afterDiscount * TAX_RATE;

        return afterDiscount + tax;
    }

    public boolean isEligibleForDiscount(double amount){
        return amount >= DISCOUNT_THRESHOLD;
    }
}
