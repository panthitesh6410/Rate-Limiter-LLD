package com.rate.limiter;

import lombok.Data;

import java.sql.Timestamp;

@Data
public class TokenBucket {
    private int size;
    private int tokens;
    private Timestamp refillTimestamp;
    private double refillRatePerSecond=0.5;     // 5 tokens / 10 seconds refill rate.

    public TokenBucket(int size, int tokens, Timestamp timestamp) {
        this.size = size;
        this.tokens = tokens;
        this.refillTimestamp = timestamp;
    }
}
