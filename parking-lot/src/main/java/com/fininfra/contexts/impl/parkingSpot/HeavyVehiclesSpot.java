package com.fininfra.contexts.impl.parkingSpot;

import com.fininfra.contexts.impl.Location;
import com.fininfra.contexts.intf.ParkingSpot;
import com.fininfra.contexts.intf.VehicleType;

public class HeavyVehiclesSpot extends ParkingSpot {

    public HeavyVehiclesSpot(int floor, int slotNumber, Location location) {
        super(floor, slotNumber, VehicleType.HEAVY_VEHICLE, location);
    }

}
