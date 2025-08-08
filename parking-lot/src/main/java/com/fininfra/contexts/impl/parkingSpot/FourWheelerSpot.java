package com.fininfra.contexts.impl.parkingSpot;

import com.fininfra.contexts.impl.Location;
import com.fininfra.contexts.intf.ParkingSpot;
import com.fininfra.contexts.intf.VehicleType;

public class FourWheelerSpot extends ParkingSpot {

    public FourWheelerSpot(int floor, int slotNumber, Location location) {
        super(floor, slotNumber, VehicleType.FOUR_WHEELER, location);
    }
}
