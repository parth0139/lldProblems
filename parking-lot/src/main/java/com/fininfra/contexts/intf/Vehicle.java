package com.fininfra.contexts.intf;

public abstract class Vehicle {
   protected String numberPlate;
   protected VehicleType type;

   protected Vehicle(String numberPlate, VehicleType type) {
      this.numberPlate = numberPlate;
      this.type = type;
   }
    public String getNumberPlate() {
       return numberPlate;
    }
    public VehicleType getType() {
       return type;
    }
}
