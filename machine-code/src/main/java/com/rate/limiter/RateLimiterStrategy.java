package com.rate.limiter;

public interface RateLimiterStrategy {
    boolean isAllowed(String userId);
}
