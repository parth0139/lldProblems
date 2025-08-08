package com.fininfra.contexts.impl.gates;

import com.fininfra.contexts.impl.Location;
import com.fininfra.contexts.impl.ParkingFloor;
import com.fininfra.contexts.impl.ParkingLot;
import com.fininfra.contexts.impl.Ticket;
import com.fininfra.contexts.intf.Gate;
import com.fininfra.contexts.intf.ParkingSpot;
import com.fininfra.contexts.intf.PricingStrategy;
import com.fininfra.contexts.intf.Vehicle;

public class EntranceGate extends Gate {
    public EntranceGate(int gateId, Location location) {
        super(gateId, location);
    }

    public Ticket parkVehicle(Vehicle vehicle, PricingStrategy pricingStrategy) {
        ParkingSpot spot = allocateParkingSpot(vehicle);
        if (spot == null) {
            System.out.println("No available parking spot for vehicle type: " + vehicle.getType());
            return null;
        }
        System.out.println("Vehicle parked: "+vehicle.getNumberPlate());
        return new Ticket(vehicle, spot, this, pricingStrategy);
    }

    private ParkingSpot allocateParkingSpot(Vehicle vehicle){
        ParkingLot parkingLot = ParkingLot.getInstance();
        ParkingFloor parkingFloor=null;
        ParkingSpot nearestSlot = null;
        double minDistance = Double.MAX_VALUE;
        for (ParkingFloor floor : parkingLot.getParkingFloors()) {
            for (ParkingSpot slot : floor.getAvailableSpots()) {
                if (slot.getSlotType()==vehicle.getType() && !slot.isOccupied()) {
                    double distance = computeDistance(location, slot.getLocation());
                    if (distance < minDistance) {
                        parkingFloor = floor;
                        minDistance = distance;
                        nearestSlot = slot;
                    }
                }
            }
        }
        if (nearestSlot != null) {
            nearestSlot.parkVehicle(vehicle);
            parkingFloor.addFilledSlots(nearestSlot);
            return nearestSlot;
        }
        return null;
    }

    private double computeDistance(Location gate, Location spot){
        return Math.sqrt(Math.pow(gate.getX() - spot.getX(), 2) + Math.pow(gate.getY() -spot.getY(), 2));
    }
}
