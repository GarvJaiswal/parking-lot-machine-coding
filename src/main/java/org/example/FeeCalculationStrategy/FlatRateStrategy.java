package org.example.FeeCalculationStrategy;


import org.example.models.Token;
import org.example.models.enums.VehicleType;

import java.time.LocalDateTime;
import java.util.EnumMap;
import java.util.Map;

/** One price per vehicle type, however long the stay -- e.g. for a concert or match day. */
public class FlatRateStrategy implements FeeCalculationStrategy {
    private final Map<VehicleType, Integer> flatFee;

    public FlatRateStrategy(Map<VehicleType, Integer> flatFee) {
        this.flatFee = new EnumMap<>(flatFee);
    }

    @Override
    public int calculateFee(Token token, LocalDateTime exitTime) {
        VehicleType type = token.getAssignedVehicle().getVehicleType();
        Integer fee = flatFee.get(type);
        if (fee == null) {
            throw new IllegalStateException("no flat fee configured for " + type);
        }
        return fee;
    }
}