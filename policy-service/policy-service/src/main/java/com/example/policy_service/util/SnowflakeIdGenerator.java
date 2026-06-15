package com.example.policy_service.util;

import org.springframework.stereotype.Component;

@Component
public class SnowflakeIdGenerator {

    private static final long EPOCH = 1672531200000L;
    private long sequence = 0L;
    private long lastTimestamp = -1L;

    public synchronized String nextId() {
        long timestamp = System.currentTimeMillis();

        if (timestamp == lastTimestamp) {
            sequence++;
        } else {
            sequence = 0;
            lastTimestamp = timestamp;
        }

        long id = (timestamp - EPOCH) << 12 | sequence;
        return String.valueOf(id);
    }
}