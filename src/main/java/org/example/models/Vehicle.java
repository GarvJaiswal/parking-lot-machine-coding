package org.example.models;

import org.example.models.enums.VehicleType;

public class Vehicle {
    private final String plate;
    private final String owner;
    private final VehicleType vehicleType;

    public Vehicle(String plate, String owner, VehicleType vehicleType) {
        this.plate = plate;
        this.owner = owner;
        this.vehicleType = vehicleType;
    }

    public String getPlate() {
        return plate;
    }

    public String getOwner() {
        return owner;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    @Override
    public String toString() {
        return plate + " (" + vehicleType + ")";
    }
}