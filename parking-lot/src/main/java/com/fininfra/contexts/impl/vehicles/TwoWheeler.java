package com.fininfra.contexts.impl.vehicles;

import com.fininfra.contexts.intf.Vehicle;
import com.fininfra.contexts.intf.VehicleType;

public class TwoWheeler extends Vehicle {
    public TwoWheeler(String numberPlate) {
        super(numberPlate, VehicleType.TWO_WHEELER);
    }
}
