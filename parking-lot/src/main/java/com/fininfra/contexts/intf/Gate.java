package com.fininfra.contexts.intf;

import com.fininfra.contexts.impl.Location;

public abstract class Gate {
    protected int gateId;
    protected Location location;
    protected Gate (int gateId, Location location) {
        this.gateId = gateId;
        this.location = location;
    }

    public int getGateId() {
        return gateId;
    }

    public Location getLocation() {
        return location;
    }
}
