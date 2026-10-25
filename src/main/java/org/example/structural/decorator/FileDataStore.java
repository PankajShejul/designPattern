package org.example.structural.decorator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileDataStore implements DataStore{
    private final String basePath;

    public FileDataStore(String basePath) {
        this.basePath = basePath;
    }

    @Override
    public void write(String key, byte[] data) throws IOException {
        Path path = Path.of(basePath, key);
        Files.write(path, data);
    }

    @Override
    public byte[] read(String key) throws IOException {
        Path filePath = Path.of(basePath, key);
        return Files.readAllBytes(filePath);
    }
}
