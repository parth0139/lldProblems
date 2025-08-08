package com.fininfra.contexts.impl.payments;

import com.fininfra.contexts.intf.PaymentStrategy;

public class Paytm implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        // Logic to process Paytm payment
        System.out.println("Paid " + amount + " using Paytm.");
    }

}
