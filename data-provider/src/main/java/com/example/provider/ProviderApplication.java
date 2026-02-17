package com.example.provider;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProviderApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProviderApplication.class, args);

        System.out.println("\n========================================");
        System.out.println("  DATA PROVIDER (STAGE 1) - SKELETON");
        System.out.println("========================================");
        System.out.println("  Status: Application started");
        System.out.println("  Port: ${SERVER_PORT}");
        System.out.println("  Strategy: ${DATA_STRATEGY}");
        System.out.println("  Next step: Implement data generation");
        System.out.println("========================================\n");
    }
}
