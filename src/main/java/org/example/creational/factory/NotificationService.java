package org.example.creational.factory;

public class NotificationService {
    private NotificationChannelFactory notificationChannelFactory;

    public NotificationService(NotificationChannelFactory notificationChannelFactory) {
        this.notificationChannelFactory = notificationChannelFactory;
    }

    public void sendNotification(String userId, String message, String channelType) {
        NotificationChannel notificationChannel = this.notificationChannelFactory.create(channelType);
        notificationChannel.send(userId, message);
    }
}
