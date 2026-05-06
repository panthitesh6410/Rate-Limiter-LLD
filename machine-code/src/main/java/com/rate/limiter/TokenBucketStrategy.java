package com.rate.limiter;


import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Map;

public class TokenBucketStrategy implements RateLimiterStrategy {

    Map<String, TokenBucket> tokenBucketMap = new HashMap<String, TokenBucket>();

    @Override
    public boolean isAllowed(String userId) {
        if(!tokenBucketMap.containsKey(userId)){
            tokenBucketMap.put(userId, new TokenBucket(5, 5, new Timestamp(System.currentTimeMillis())));
        }
        refillTokenBucket(userId);
        if(tokenBucketMap.get(userId).getTokens() >= 1){
            tokenBucketMap.get(userId).setTokens(tokenBucketMap.get(userId).getTokens() - 1);
            return true;
        }
        return false;
    }

    public void refillTokenBucket(String userId) {
        TokenBucket tokenBucket = tokenBucketMap.get(userId);
        Timestamp refillTimestamp = tokenBucket.getRefillTimestamp();
        Timestamp now = new Timestamp(System.currentTimeMillis());
        long milliSecondsPassed = now.getTime() - refillTimestamp.getTime();
        double secondsPassed = milliSecondsPassed / 1000.0;
        int tokensToAdd = (int) (secondsPassed * tokenBucket.getRefillRatePerSecond());
        if(tokensToAdd > 0){
            tokenBucket.setTokens(Math.min(tokenBucket.getSize(), tokenBucket.getTokens()+tokensToAdd));
            tokenBucket.setRefillTimestamp(now);
        }
    }
}
