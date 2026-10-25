package org.example.structural.adapter;

public class StripePaymentAdapter implements PaymentProcessor{
    private final StripeClient stripeClient;

    public StripePaymentAdapter(StripeClient stripeClient) {
        this.stripeClient = stripeClient;
    }
    @Override
    public PaymentResult charge(String customerId, Money amount) {
        return null;
    }

    @Override
    public PaymentResult refund(String transactionId, Money amount) {
        return null;
    }
}
