package com.example.proxy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProxyApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProxyApplication.class, args);

        System.out.println("\n========================================");
        System.out.println("  PROXY SERVICE (STAGE 1) - SKELETON");
        System.out.println("========================================");
        System.out.println("  Status: Application started");
        System.out.println("  Port: ${SERVER_PORT}");
        System.out.println("  Next step: Implement routing logic");
        System.out.println("========================================\n");
    }
}
