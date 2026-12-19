package org.example.behavioural.state;

public class DeliveredState implements OrderState {

    @Override
    public void confirm(OrderContext context) {
        throw new RuntimeException("Already delivered");
    }

    @Override
    public void ship(OrderContext context) {
        throw new RuntimeException("Already delivered");
    }

    @Override
    public void deliver(OrderContext context) {
        throw new RuntimeException("Already delivered");
    }

    @Override
    public void cancel(OrderContext context) {
        throw new RuntimeException("Already delivered");
    }

    @Override
    public String getStateName() {
        return "DELIEVERED";
    }
}
