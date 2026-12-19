package org.example.behavioural.state;

public class ConfirmedState implements OrderState {


    @Override
    public void confirm(OrderContext context) {
        throw new RuntimeException("Order is already confirmed");
    }

    @Override
    public void ship(OrderContext context) {
        context.setState(new ShippedState());
    }

    @Override
    public void deliver(OrderContext context) {
        throw new RuntimeException("Cannot deliver before shipping");
    }

    @Override
    public void cancel(OrderContext context) {
        context.getPaymentService().refund(context.getTransactionId());
        context.setState(new CancelledState());
    }

    @Override
    public String getStateName() {
        return "CONFIRMED";
    }
}
