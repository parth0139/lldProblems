package com.fininfra.contexts.impl.factory;

import com.fininfra.contexts.impl.pricing.DayBasisCharge;
import com.fininfra.contexts.impl.pricing.HourlyCharge;
import com.fininfra.contexts.intf.PricingStrategy;

public class PricingFactory {
    public static PricingStrategy getPriceStrategy(String strategyType) {
        if (strategyType == null) {
           throw new IllegalArgumentException("Strategy type cannot be null");
        }
        if (strategyType.equalsIgnoreCase("HOURLY")) {
            return HourlyCharge.getInstance();
        } else if (strategyType.equalsIgnoreCase("DAILY")) {
            return DayBasisCharge.getInstance();
        }else {
            throw new IllegalArgumentException("Unsupported pricing strategy type: " + strategyType);
        }
    }
}
