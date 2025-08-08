package com.fininfra.contexts.impl.pricing;

import com.fininfra.contexts.impl.Ticket;
import com.fininfra.contexts.intf.PricingStrategy;
import com.fininfra.contexts.intf.VehicleType;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class HourlyCharge extends PricingStrategy {
    private static final HourlyCharge instance = new HourlyCharge();
    private HourlyCharge() {
        super();
    }

    public static HourlyCharge getInstance() {
        return instance;
    }

    public double calculatePrice(Ticket ticket) {
       if (ticket == null) {
          return 0;
       }
       VehicleType type = ticket.getVehicle().getType();
       double basePrice = getPrice(type);
       long hoursParked = calculateHoursBetween(ticket.getEntryTime(), new Timestamp(System.currentTimeMillis()));

       return basePrice*hoursParked;
    }

    private long calculateHoursBetween(Timestamp startTimestamp, Timestamp endTimestamp) {
        Instant startInstant = startTimestamp.toInstant();
        Instant endInstant = endTimestamp.toInstant();

        return ChronoUnit.HOURS.between(startInstant, endInstant)+1;
    }

}
