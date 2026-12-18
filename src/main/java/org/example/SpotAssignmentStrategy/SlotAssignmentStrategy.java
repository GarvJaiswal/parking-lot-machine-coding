package org.example.SpotAssignmentStrategy;

import org.example.models.Gate;
import org.example.models.ParkingLot;
import org.example.models.ParkingSpot;
import org.example.models.enums.VehicleType;

import java.util.Optional;

/**
 * How the entry gate picks a spot. Every strategy must respect the exact-type rule (a vehicle only
 * gets a spot of its own type) and skip closed floors; they differ in WHICH free spot they pick.
 * Empty result = no free spot of that type, and the vehicle is turned away.
 */
public interface SlotAssignmentStrategy {
    Optional<ParkingSpot> assignSlot(ParkingLot parkingLot, VehicleType vehicleType, Gate entryGate);
}