package org.example.behavioural.state;

public class ShippedState implements OrderState {

    @Override
    public void confirm(OrderContext context) {

    }

    @Override
    public void ship(OrderContext context) {

    }

    @Override
    public void deliver(OrderContext context) {

    }

    @Override
    public void cancel(OrderContext context) {

    }

    @Override
    public String getStateName() {
        return "SHIPPED";
    }
}
