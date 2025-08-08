package com.fininfra.contexts.impl.factory;

import com.fininfra.contexts.constants.PaymentsConstant;
import com.fininfra.contexts.impl.payments.CashPayment;
import com.fininfra.contexts.impl.payments.Gpay;
import com.fininfra.contexts.impl.payments.Paytm;
import com.fininfra.contexts.intf.PaymentStrategy;

public class PaymentFactory {
    public static PaymentStrategy getPaymentStrategy(String paymentType) {
        if (paymentType == null) {
            throw new IllegalArgumentException("Payment type cannot be null");
        }
        return switch (paymentType.toUpperCase()) {
            case PaymentsConstant.CASH -> new CashPayment();
            case PaymentsConstant.PAYTM -> new Paytm();
            case PaymentsConstant.GPAY -> new Gpay();
            default -> throw new IllegalArgumentException("Unknown payment type: " + paymentType);
        };

    }
}
