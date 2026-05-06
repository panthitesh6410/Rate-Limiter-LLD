package com.rate.limiter;

public class RateLimiter {
    private RateLimiterStrategy rateLimiterStrategy;

    public RateLimiter(RateLimiterStrategy type) {
        this.rateLimiterStrategy = type;
        System.out.println("RateLimiter init...");
    }

    public boolean isAllowed(String userId) {
        return rateLimiterStrategy.isAllowed(userId);
    }


}
