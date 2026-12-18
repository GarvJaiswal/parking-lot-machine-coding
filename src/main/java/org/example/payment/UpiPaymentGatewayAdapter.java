package org.example.payment;


import org.example.models.enums.PaymentStatus;

/**
 * Adapter: makes the third-party UPI SDK look like our PaymentGateway. It translates the call
 * (rupees -> paise, bill number -> remarks) and the result ("00" -> SUCCESS, anything else -> FAILED).
 * Switching providers later means writing another adapter; nothing else changes.
 */
public class UpiPaymentGatewayAdapter implements PaymentGateway {
    private final ThirdPartyUpiClient client;

    public UpiPaymentGatewayAdapter(ThirdPartyUpiClient client) {
        this.client = client;
    }

    @Override
    public PaymentStatus pay(String billNumber, int amount, String paidBy) {
        ThirdPartyUpiClient.CollectResponse response = client.collectRequest(paidBy, amount * 100L, "parking bill " + billNumber);
        return "00".equals(response.getCode()) ? PaymentStatus.SUCCESS : PaymentStatus.FAILED;
    }
}