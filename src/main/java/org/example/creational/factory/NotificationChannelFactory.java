package org.example.creational.factory;

import java.util.Map;

public class NotificationChannelFactory {
    private final Map<String, NotificationChannel> channels;

    public NotificationChannelFactory(Map<String, NotificationChannel> channels) {
        this.channels = channels;
    }

    public NotificationChannel create(String channelType) throws RuntimeException {
        NotificationChannel channel = channels.get(channelType);
        if(channel == null) throw new RuntimeException("UnSupported Channel");
        return channel;
    }
}
