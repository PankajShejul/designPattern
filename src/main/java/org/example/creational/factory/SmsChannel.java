package org.example.creational.factory;

public class SmsChannel implements NotificationChannel{
    private SmsGateway smsGateway;

    public SmsChannel(SmsGateway smsGateway) {
        this.smsGateway = smsGateway;
    }

    @Override
    public void send(String userId, String message) {
        smsGateway.send(userId, message);
    }
}

class SmsGateway {
    public void send(String userId, String message) {

    }
}
