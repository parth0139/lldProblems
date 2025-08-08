package com.fininfra.contexts.impl.payments;

import com.fininfra.contexts.intf.PaymentStrategy;

public class Paytm implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paid " + amount + " using Paytm.");
    }

}
