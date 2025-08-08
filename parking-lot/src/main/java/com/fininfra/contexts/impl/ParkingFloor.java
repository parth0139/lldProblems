package com.fininfra.contexts.impl;

import com.fininfra.contexts.intf.ParkingSpot;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {
    private final List<ParkingSpot> availableSpots;
    private final List<ParkingSpot> filledSlots;
    int floorId;

    public ParkingFloor(int floorNumber){
        availableSpots= new ArrayList<>();
        filledSlots= new ArrayList<>();
        this.floorId =  floorNumber;
    }

    public synchronized void addAvailableSpots(ParkingSpot spot){
        filledSlots.remove(spot);
        availableSpots.add(spot);
    }
    public synchronized void addFilledSlots(ParkingSpot spot){
        availableSpots.remove(spot);
        filledSlots.add(spot);
    }
    public List<ParkingSpot> getAvailableSpots(){
        return availableSpots;
    }
    public List<ParkingSpot> getFilledSlots(){
        return filledSlots;
    }
    public int getFloorId(){
      return floorId;
    }
}
