package org.example.structural.decorator;

import java.io.IOException;

public class EncryptionDecorator implements DataStore {
    private final DataStore delegate;
    private final EncryptionService encryptionService;

    public EncryptionDecorator(EncryptionService encyptionService, DataStore delegate) {
        this.delegate = delegate;
        this.encryptionService = encyptionService;
    }


    @Override
    public void write(String key, byte[] data) throws IOException {
        byte[] encrypted = encryptionService.encrypt(data);
        delegate.write(key, encrypted);
    }

    @Override
    public byte[] read(String key) throws IOException {
        byte[] encrypted = delegate.read(key);
        byte[] decrypt = encryptionService.decrypt(encrypted);
        return decrypt;
    }
}

class EncryptionService {
    public byte[] encrypt(byte[] data) {
        return data;
    }

    public byte[] decrypt(byte[] data) {
        return data;
    }
}
