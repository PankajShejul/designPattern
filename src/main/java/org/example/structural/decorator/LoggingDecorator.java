package org.example.structural.decorator;

import java.io.IOException;
import java.util.logging.Logger;

public class LoggingDecorator implements DataStore{
    private final DataStore delegate;
    private final Logger logger;

    public LoggingDecorator(DataStore delegate, Logger logger) {
        this.delegate = delegate;
        this.logger = logger;
    }


    @Override
    public void write(String key, byte[] data) throws IOException {
        logger.info("Writing "+data.length+" bytes to key: "+key);
        long startTime = System.currentTimeMillis();
        delegate.write(key, data);
        long duration = System.currentTimeMillis() - startTime;
        logger.info("Write completed in "+duration+" ms");
    }

    @Override
    public byte[] read(String key) throws IOException {
        logger.info("Reading key: "+key);
        byte[] data = delegate.read(key);
        logger.info("Read bytes "+data.length+" from key: "+key);
        return data;
    }
}
