package com.ratelimiter;

import java.util.concurrent.ConcurrentHashMap;

class RateLimiter {

    private static ConcurrentHashMap<String, Bucket> requestCounts = new ConcurrentHashMap<>();

    public boolean isAllowed(String ipAddress) {
        Bucket bucket;
        if (requestCounts.containsKey(ipAddress)) {
            bucket = requestCounts.get(ipAddress);
        } else {
            bucket = new Bucket();
            requestCounts.put(ipAddress, bucket);
        }
        synchronized (bucket) {
            return bucket.request();
        }
    }

    class Bucket {
        private int capacity = 10;
        private int count = 0;
        private long lastRefillTime = System.currentTimeMillis();

        void refill() {
            count = 0;
            lastRefillTime = System.currentTimeMillis();
        }

        boolean request() {
            
            if (System.currentTimeMillis() - lastRefillTime > 60000) {
                refill();
            }
            if (count < capacity) {
                count++;
                return true;
            } 
            return false;
        }
    }
}