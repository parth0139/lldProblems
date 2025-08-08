package com.fininfra.contexts.impl;

import com.fininfra.contexts.intf.Gate;
import com.fininfra.contexts.intf.ParkingSpot;
import com.fininfra.contexts.intf.PricingStrategy;
import com.fininfra.contexts.intf.Vehicle;

import java.sql.Timestamp;
import java.util.UUID;

public class Ticket {
    Vehicle vehicle;
    String ticketNumber;
    Timestamp entryTime;
    Gate entryGate;
    ParkingSpot parkingSlot;
    PricingStrategy pricingStrategy;

    public Ticket(Vehicle vehicle, ParkingSpot parkingSlot, Gate entryGate, PricingStrategy strategy) {
        this.vehicle = vehicle;
        this.ticketNumber = UUID.randomUUID().toString();
        this.entryTime = new Timestamp(System.currentTimeMillis());
        this.parkingSlot = parkingSlot;
        this.entryGate = entryGate;
        this.pricingStrategy = strategy;

        ParkingLot.getInstance().addActiveTicket(this);
        System.out.println("Ticket generated");
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getTicketNumber() {
        return ticketNumber;
    }

    public Timestamp getEntryTime() {
        return entryTime;
    }

    public Gate getEntryGate() {
        return entryGate;
    }

    public ParkingSpot getParkingSlot() {
        return parkingSlot;
    }
    public PricingStrategy getPricingStrategy() {
        return pricingStrategy;
    }
}
