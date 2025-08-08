package com.fininfra.contexts.impl;

import com.fininfra.contexts.impl.gates.EntranceGate;
import com.fininfra.contexts.impl.gates.ExitGate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLot {
    private static ParkingLot instance;
    private List<ParkingFloor> parkingFloors;
    private List<EntranceGate> entranceGates;
    private List<ExitGate> exitGates;
    private Map<String, Ticket> activeTickets;

    private ParkingLot() {
       this.parkingFloors = new ArrayList<>();
       this.entranceGates = new ArrayList<>();
       this.exitGates = new ArrayList<>();
       this.activeTickets = new HashMap<>();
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

    public static void setInstance(ParkingLot instance) {
        ParkingLot.instance = instance;
    }

    public void setParkingFloors(List<ParkingFloor> parkingFloors) {
        this.parkingFloors = parkingFloors;
    }

    public List<EntranceGate> getEntranceGates() {
        return entranceGates;
    }

    public void setEntranceGates(List<EntranceGate> entranceGates) {
        this.entranceGates = entranceGates;
    }

    public List<ExitGate> getExitGates() {
        return exitGates;
    }

    public void setExitGates(List<ExitGate> exitGates) {
        this.exitGates = exitGates;
    }

    public Map<String, Ticket> getActiveTickets() {
        return activeTickets;
    }

    public void addActiveTicket(Ticket ticket) {
        this.activeTickets.put(ticket.getTicketNumber(), ticket);
    }
    public void removeActiveTicket(Ticket ticket) {
        this.activeTickets.remove(ticket.getTicketNumber());
    }
}
