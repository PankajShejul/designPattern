package org.example.structural.adapter;

public class StripeClient {
    public StripeCharge createCharge(long amountInCents, String currency,
                                     String customerToken) {
        return null;
    }
    public StripeRefund createRefund(String chargeId, long amountInCents) {
        return null;
    }

}


class StripeCharge {}
class StripeRefund {}