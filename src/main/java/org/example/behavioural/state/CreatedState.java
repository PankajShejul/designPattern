package org.example.behavioural.state;

public class CreatedState implements OrderState{
    @Override
    public void confirm(OrderContext context) {
        context.setState(new ConfirmedState());
    }

    @Override
    public void ship(OrderContext context) {
        throw new RuntimeException("Cannot Ship before confirming");
    }

    @Override
    public void deliver(OrderContext context) {
        throw new RuntimeException("Cannot Deliver before confirming");
    }

    @Override
    public void cancel(OrderContext context) {
        context.setState(new CancelledState());
    }

    @Override
    public String getStateName() {
        return "CREATED";
    }
}
