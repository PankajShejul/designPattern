package org.example.behavioural.state;

public class CancelledState implements OrderState{
    @Override
    public void confirm(OrderContext context) {
        throw new RuntimeException("Cannot Confirm once cancelled");
    }

    @Override
    public void ship(OrderContext context) {
        throw new RuntimeException("Cannot Ship once cancelled");

    }

    @Override
    public void deliver(OrderContext context) {
        throw new RuntimeException("Cannot Deliver once cancelled");

    }

    @Override
    public void cancel(OrderContext context) {
        throw new RuntimeException("Order already cancelled");
    }

    @Override
    public String getStateName() {
        return "CANCELLED";
    }
}
