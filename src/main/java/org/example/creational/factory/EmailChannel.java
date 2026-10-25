package org.example.creational.factory;



public class EmailChannel implements NotificationChannel{
    private EmailClient emailClient;

    public EmailChannel(EmailClient emailClient) {
        this.emailClient = emailClient;
    }

    public void send(String userId, String message) {
        String address = "UserDirectory.lookupEmail(userId)";
        emailClient.send(address, message);
    }
}


class EmailClient {
    public void send(String address, String message) {

    }
}