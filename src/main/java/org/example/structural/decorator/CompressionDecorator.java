package org.example.structural.decorator;

import java.io.IOException;

public class CompressionDecorator implements DataStore{
    private final DataStore delegate;

    public CompressionDecorator(DataStore delegate) {
        this.delegate = delegate;
    }

    @Override
    public void write(String key, byte[] data) throws IOException {
        byte[] compressed = GzipCompressor.compressor(data);
        delegate.write(key, compressed);
    }

    @Override
    public byte[] read(String key) throws IOException {
        byte[] data = delegate.read(key);
        byte[] decompressed = GzipCompressor.decompressor(data);
        return decompressed;
    }
}

class GzipCompressor{
    public static byte[] compressor(byte[] data) {
        return data;
    }

    public static byte[] decompressor(byte[] data) {
        return data;
    }
}
