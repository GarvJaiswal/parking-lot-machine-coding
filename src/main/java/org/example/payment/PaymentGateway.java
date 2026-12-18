package org.example.payment;

import org.example.models.enums.PaymentStatus;

/** What our system expects from any online payment provider. Providers are plugged in through adapters. */
public interface PaymentGateway {
    PaymentStatus pay(String billNumber, int amount, String paidBy);
}
