package org.example.structural.decorator;

import java.io.IOException;

public interface DataStore {
    void write(String key, byte[] data) throws IOException;
    byte[] read(String key) throws IOException;
}
