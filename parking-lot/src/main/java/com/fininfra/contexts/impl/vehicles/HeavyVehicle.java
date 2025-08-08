package com.fininfra.contexts.impl.vehicles;

import com.fininfra.contexts.intf.Vehicle;
import com.fininfra.contexts.intf.VehicleType;

public class HeavyVehicle extends Vehicle {
    public HeavyVehicle(String numberPlate) {
        super(numberPlate, VehicleType.HEAVY_VEHICLE);
    }
}
