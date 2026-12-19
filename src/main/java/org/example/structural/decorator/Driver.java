package org.example.structural.decorator;

import java.util.logging.Logger;

public class Driver {
    public void drive() {
        DataStore simpleStore = new FileDataStore("/data");
        DataStore loggedStore = new LoggingDecorator(new FileDataStore("/data"), Logger.getLogger("DecoratorDriver"));
        DataStore fullStore = new LoggingDecorator(
                new CompressionDecorator(
                        new EncryptionDecorator(new EncryptionService(),
                                new FileDataStore("/data"))),
                Logger.getLogger("DecoratorDriver"));
    }
}
