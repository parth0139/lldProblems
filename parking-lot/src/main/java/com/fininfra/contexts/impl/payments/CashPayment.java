package com.fininfra.contexts.impl.payments;

import com.fininfra.contexts.intf.PaymentStrategy;

public class CashPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        // Logic to process cash payment
        System.out.println("Paid " + amount + " in cash.");
    }
}
