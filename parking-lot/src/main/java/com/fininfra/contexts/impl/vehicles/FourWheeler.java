package com.fininfra.contexts.impl.vehicles;

import com.fininfra.contexts.intf.Vehicle;
import com.fininfra.contexts.intf.VehicleType;

public class FourWheeler extends Vehicle {
    public FourWheeler(String numberPlate) {
        super(numberPlate, VehicleType.FOUR_WHEELER);
    }
}
