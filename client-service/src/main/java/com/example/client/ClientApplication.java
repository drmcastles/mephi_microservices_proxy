package com.example.client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ClientApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClientApplication.class, args);

        System.out.println("\n========================================");
        System.out.println("  CLIENT SERVICE (STAGE 1) - SKELETON");
        System.out.println("========================================");
        System.out.println("  Status: Application started");
        System.out.println("  Port: ${SERVER_PORT}");
        System.out.println("  Next step: Implement data fetching");
        System.out.println("========================================\n");
    }
}
