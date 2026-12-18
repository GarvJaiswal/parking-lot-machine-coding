package org.example.SpotAssignmentStrategy;


import org.example.models.Floor;
import org.example.models.Gate;
import org.example.models.ParkingLot;
import org.example.models.ParkingSpot;
import org.example.models.enums.VehicleType;

import java.util.Comparator;
import java.util.Optional;

/**
 * The busy-day choice: send the vehicle to the open floor with the MOST free spots of its type, so
 * arrivals spread across floors (and ramps) instead of queueing for the ground floor.
 * Ties go to the lower floor.
 */
public class LeastOccupiedFloorStrategy implements SlotAssignmentStrategy {
    @Override
    public Optional<ParkingSpot> assignSlot(
            ParkingLot parkingLot,
            VehicleType vehicleType,
            Gate entryGate) {

        Optional<Floor> bestFloor = parkingLot.getFloors().stream()
                .filter(floor -> floor.isOpen() && floor.countAvailable(vehicleType) > 0)
                .max(Comparator.comparingInt(
                        floor -> Math.toIntExact(floor.countAvailable(vehicleType))
                ));

        return bestFloor.flatMap(floor ->
                floor.getSpots().stream()
                        .filter(spot -> spot.isAvailableFor(vehicleType))
                        .findFirst()
        );
    }
}