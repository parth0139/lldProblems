package com.fininfra.contexts.impl.gates;

import com.fininfra.contexts.impl.Location;
import com.fininfra.contexts.impl.ParkingFloor;
import com.fininfra.contexts.impl.ParkingLot;
import com.fininfra.contexts.impl.Ticket;
import com.fininfra.contexts.intf.Gate;
import com.fininfra.contexts.intf.ParkingSpot;
import com.fininfra.contexts.intf.PaymentStrategy;

import java.util.List;

public class ExitGate extends Gate {
    public ExitGate(int gateId, Location location) {
        super(gateId, location);
    }
    public void vehicleExit(Ticket ticket, PaymentStrategy paymentStrategy){
        ParkingSpot parkingSpot = ticket.getParkingSlot();
        paymentStrategy.pay(
            ticket.getPricingStrategy().calculatePrice(ticket)
        );
        updateParkingSpotStatus(parkingSpot);
        ParkingLot.getInstance().removeActiveTicket(ticket);
        System.out.println("vehicle exited: " + ticket.getVehicle().getNumberPlate());
    }

    private void updateParkingSpotStatus(ParkingSpot parkingSpot) {
        List<ParkingFloor> parkingFloors = ParkingLot.getInstance().getParkingFloors();
        parkingSpot.removeVehicle();
        int floorId = parkingSpot.getFloorId();
        for (ParkingFloor parkingFloor : parkingFloors) {
            if (parkingFloor.getFloorId() == floorId) {
                parkingFloor.addAvailableSpots(parkingSpot);
                return;
            }
        }
    }
}
