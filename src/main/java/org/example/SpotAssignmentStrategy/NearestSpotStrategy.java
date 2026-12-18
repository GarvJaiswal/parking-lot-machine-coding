package org.example.SpotAssignmentStrategy;

import org.example.models.Floor;
import org.example.models.Gate;
import org.example.models.ParkingLot;
import org.example.models.ParkingSpot;
import org.example.models.enums.VehicleType;

import java.util.Optional;

/**
 * The normal-day choice: the first free spot of the right type, from the ground floor up, so the
 * driver parks as close to the entrance as possible. On a busy day this sends every car to the same
 * floor and ramp first.
 */
public class NearestSpotStrategy implements SlotAssignmentStrategy {
    @Override
    public Optional<ParkingSpot> assignSlot(ParkingLot parkingLot, VehicleType vehicleType, Gate entryGate) {
        for (Floor floor : parkingLot.getFloors()) {
            if (!floor.isOpen()) {
                continue;
            }
            for (ParkingSpot spot : floor.getSpots()) {
                if (spot.isAvailableFor(vehicleType)) {
                    return Optional.of(spot);
                }
            }
        }
        return Optional.empty();
    }
}