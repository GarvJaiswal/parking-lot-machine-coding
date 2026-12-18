package org.example.models;

import org.example.models.enums.PaymentMode;
import org.example.models.enums.PaymentStatus;

/** One payment attempt towards a bill. Failed attempts are kept too (with status FAILED). */
public class Payment {
    private final String paymentId;
    private final PaymentStatus status;
    private final int amount;
    private final PaymentMode mode;
    private final String paidBy;

    public Payment(String paymentId, PaymentStatus status, int amount, PaymentMode mode, String paidBy) {
        this.paymentId = paymentId;
        this.status = status;
        this.amount = amount;
        this.mode = mode;
        this.paidBy = paidBy;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public int getAmount() {
        return amount;
    }

    public PaymentMode getMode() {
        return mode;
    }

    public String getPaidBy() {
        return paidBy;
    }

    @Override
    public String toString() {
        return paymentId + ": Rs " + amount + " by " + mode + " from " + paidBy + " -> " + status;
    }
}