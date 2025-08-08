package com.fininfra.contexts.intf;

import com.fininfra.contexts.impl.Location;

public abstract class ParkingSpot {
    protected int floorId;
    protected int slotNumber;
    protected Location location;
    protected VehicleType slotType;
    protected boolean isOccupied;
    protected Vehicle vehicle;

    protected ParkingSpot(int floor, int slotNumber, VehicleType slotType, Location location) {
        this.floorId = floor;
        this.slotNumber = slotNumber;
        this.slotType = slotType;
        this.isOccupied = false;
        this.vehicle = null;
        this.location = location;
    }

    public synchronized boolean parkVehicle(Vehicle vehicle) {
        if (isOccupied || vehicle.getType() != slotType) {
            System.out.println("already booked slot, select other spot");
            return false;
        }
        this.vehicle = vehicle;
        this.isOccupied = true;
        return true;
    }

    public synchronized boolean removeVehicle() {
        if (!isOccupied) {
            return false;
        }
        this.vehicle = null;
        this.isOccupied = false;
        return true;
    }

    public int getFloorId() {
        return floorId;
    }

    public int getSlotNumber() {
        return slotNumber;
    }

    public VehicleType getSlotType() {
        return slotType;
    }

    public synchronized boolean isOccupied() {
        return isOccupied;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public Location getLocation(){
        return location;
    }

    public String toString() {
        return "HeavyVehiclesSpot{" +
                "floor=" + floorId +
                ", slotNumber=" + slotNumber +
                ", slotType=" + slotType +
                ", isOccupied=" + isOccupied +
                ", vehicle number=" + vehicle.getNumberPlate() +
                '}';
    }
}
