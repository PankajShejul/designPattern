package org.example.behavioural.state;


public class OrderContext {
    private OrderState currentState;
    private String orderId;
    private final PaymentService  paymentService;
    private String transactionId;

    public OrderContext(PaymentService paymentService, String orderId, OrderState currentState) {
        this.paymentService = paymentService;
        this.orderId = orderId;
        this.currentState = new CreatedState();
    }

    public void setState(OrderState newState) {
        this.currentState = newState;
    }

    public void confirm(String transactionId) {
        this.transactionId = transactionId;
        currentState.confirm(this);
    }

    public void ship() {
        currentState.ship(this);
    }

    public void deliver() {
        currentState.deliver(this);
    }

    public void cancel() {
        currentState.cancel(this);
    }

    public PaymentService getPaymentService() {
        return paymentService;
    }

    public String getTransactionId() {
        return transactionId;
    }
}
