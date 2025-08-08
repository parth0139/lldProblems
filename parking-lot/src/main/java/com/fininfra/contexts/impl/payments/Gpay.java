package com.fininfra.contexts.impl.payments;

import com.fininfra.contexts.intf.PaymentStrategy;

public class Gpay implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        // Logic to process GPay payment
        System.out.println("Paid " + amount + " using GPay.");
    }
}
