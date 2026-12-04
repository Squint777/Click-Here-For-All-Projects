package com.ratelimiter;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.net.InetSocketAddress;
import java.io.IOException;
import java.io.OutputStream;

/**
 * Hello world!
 *
 */
public class App {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);
        server.createContext("/home", new App().new HomeHandler());
        server.start();
    }

    class HomeHandler implements HttpHandler {

        public HomeHandler() {
        }

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response;
            String IPAddress = exchange.getRemoteAddress().getAddress().getHostAddress();
            if(new RateLimiter().isAllowed(IPAddress)){
                response = "Hello, World! Your IP address is: " + IPAddress + "and it was accepted";
            }
            else{
                response = "Hello, World! Your IP address is: " + IPAddress + "and it was rejected";
            }
            exchange.sendResponseHeaders(200, response.length());
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    }

}


