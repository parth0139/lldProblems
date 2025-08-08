package com.fininfra.contexts.impl.pricing;

import com.fininfra.contexts.impl.Ticket;
import com.fininfra.contexts.intf.PricingStrategy;
import com.fininfra.contexts.intf.VehicleType;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.temporal.ChronoUnit;

public class DayBasisCharge extends PricingStrategy {
    public static final double DAILY_BASE_CHARGE = 10.0;
    private static final DayBasisCharge instance= new DayBasisCharge();

    private DayBasisCharge() {
        super();
    }

    public static DayBasisCharge getInstance() {
        return instance;
    }

    public double calculatePrice(Ticket ticket) {
        if(ticket==null){
            System.out.println("Ticket is null");
            return 0;
        }
        VehicleType type = ticket.getVehicle().getType();
        double basePrice = getPrice(type);
        long daysParked = calculateDaysBetween(ticket.getEntryTime(), new Timestamp(System.currentTimeMillis()));

        return DAILY_BASE_CHARGE*basePrice*daysParked;
    }

    private long calculateDaysBetween(Timestamp startTimestamp, Timestamp endTimestamp) {
        Instant startInstant = startTimestamp.toInstant();
        Instant endInstant = endTimestamp.toInstant();

        return ChronoUnit.DAYS.between(startInstant, endInstant)+1;
    }
}
