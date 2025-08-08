package com.fininfra.contexts.impl.factory;

import com.fininfra.contexts.impl.vehicles.FourWheeler;
import com.fininfra.contexts.impl.vehicles.HeavyVehicle;
import com.fininfra.contexts.impl.vehicles.TwoWheeler;
import com.fininfra.contexts.intf.Vehicle;
import com.fininfra.contexts.intf.VehicleType;

public class VehicleFactory {
    public static Vehicle createVehicle(String numberPlate, VehicleType vehicleType) {
        return switch (vehicleType) {
            case VehicleType.TWO_WHEELER -> new TwoWheeler(numberPlate);
            case VehicleType.FOUR_WHEELER -> new FourWheeler(numberPlate);
            case VehicleType.HEAVY_VEHICLE -> new HeavyVehicle(numberPlate);
            default -> throw new IllegalArgumentException("Unsupported vehicle type: " + vehicleType);
        };
    }
}
