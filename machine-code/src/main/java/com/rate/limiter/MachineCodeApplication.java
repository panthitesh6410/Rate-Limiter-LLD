package com.rate.limiter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import  com.rate.limiter.RateLimiter;

@SpringBootApplication
public class MachineCodeApplication {

    public static void main(String[] args) {
        RateLimiter rateLimiter = new RateLimiter(new TokenBucketStrategy());
        for(int i=0;i<10;i++){
            boolean allowed = rateLimiter.isAllowed("userI");
            if(allowed) {
                System.out.println("Success");
            } else{
                System.out.println("Failure");
            }
        }
    }
}
