package com.ratelimiterwithredis;

import java.io.IOException;
import java.net.InetSocketAddress;

import com.sun.net.httpserver.HttpServer;

import redis.clients.jedis.JedisPooled;

/**
 * Hello world!
 *
 */
public class App {

    public static void main(String[] args) throws IOException {

        JedisPooled jedisPool = new JedisPooled("localhost", 6379);
        HttpServer server = HttpServer.create(new InetSocketAddress("localhost", 9000), 0);
        server.createContext("/", new HomePage(jedisPool));
        server.start();

    }

    
}
