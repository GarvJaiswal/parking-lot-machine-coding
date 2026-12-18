package org.example.FeeCalculationStrategy;
import org.example.models.Token;

import java.time.LocalDateTime;

/** How much a stay costs, in whole rupees. Swappable while the lot runs (normal days, event days, ...). */
public interface FeeCalculationStrategy {
    int calculateFee(Token token, LocalDateTime exitTime);
}