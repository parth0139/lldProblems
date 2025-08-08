package com.fininfra.contexts.impl.payments;

import com.fininfra.contexts.intf.PaymentStrategy;

public class Gpay implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using GPay.");
    }
}
