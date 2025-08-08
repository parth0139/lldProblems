package com.fininfra.contexts.impl;

import com.fininfra.contexts.impl.gates.EntranceGate;
import com.fininfra.contexts.impl.gates.ExitGate;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {
    private static ParkingLot instance;
    List<ParkingFloor> parkingFloors;
    List<EntranceGate> entranceGates;
    List<ExitGate> exitGates;

    private ParkingLot() {
       this.parkingFloors = new ArrayList<>();
       this.entranceGates = new ArrayList<>();
       this.exitGates = new ArrayList<>();
    }

    public static void init() {
        if(instance == null) {
            synchronized (ParkingLot.class) {
                if (instance == null) {
                    instance = new ParkingLot();
                }
            }
        }
    }

    public static ParkingLot getInstance() {
        if (instance == null) {
            throw new IllegalStateException("ParkingLot not initialized. Call init() first.");
        }
        return instance;
    }

    public void addParkingFloor(ParkingFloor parkingFloor){
        parkingFloors.add(parkingFloor);
    }

    public List<ParkingFloor> getParkingFloors() {
        return parkingFloors;
    }

    public void addEntranceGate(EntranceGate gate){
        entranceGates.add(gate);
    }

    public void addExitGate(ExitGate gate){
        exitGates.add(gate);
    }

    public EntranceGate getEntranceGateById(int  gateId) {
        for (EntranceGate entranceGate : entranceGates) {
            if (gateId == entranceGate.getGateId())
                return entranceGate;
        }
       throw new RuntimeException("Entrance Gate id: "+gateId+" not found");
    }

    public ExitGate getExitGateById(int gateId) {
        for (ExitGate exitGate : exitGates) {
            if (gateId == exitGate.getGateId())
                return exitGate;
        }
        throw new RuntimeException("Exit Gate with id: "+gateId+" not found");
    }

}
