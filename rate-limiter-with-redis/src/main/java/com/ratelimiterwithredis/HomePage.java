package com.ratelimiterwithredis;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import redis.clients.jedis.JedisPooled;

public class HomePage implements HttpHandler {

    JedisPooled jedisPool;

    HomePage(JedisPooled jedisPool) {
        this.jedisPool = jedisPool;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String IPAddress = exchange.getRemoteAddress().getAddress().getHostAddress();
        String response;


        boolean isAllowed = isAllowed(IPAddress);
        if(isAllowed) {
            response = "your IP address is " + IPAddress + " and it was accepted";
        } else {
            response = "your IP Address is " + IPAddress + " and your Rate limit was exceeded. Please try again later.";
        }
        

        byte[] responseBytes = response.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(isAllowed ? 200: 429, responseBytes.length);
        try (var responseBody = exchange.getResponseBody()) {
            responseBody.write(responseBytes);
        }
    }

    boolean isAllowed(String IPAddress) {
        String key = "rate limit:" + IPAddress;
        long count = jedisPool.incr(key);

        if (count == 1) {
            jedisPool.expire(key, 60);
        }

        return count <= 10;

    }
}
