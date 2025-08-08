package com.fininfra.contexts.impl.parkingSpot;

import com.fininfra.contexts.impl.Location;
import com.fininfra.contexts.intf.ParkingSpot;
import com.fininfra.contexts.intf.VehicleType;

public class TwoWheelerSpot extends ParkingSpot {

    public TwoWheelerSpot(int floor, int slotNumber, Location location) {
        super(floor, slotNumber, VehicleType.TWO_WHEELER, location);
    }

}
