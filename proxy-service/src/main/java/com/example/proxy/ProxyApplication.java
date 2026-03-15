package com.example.proxy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProxyApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProxyApplication.class, args);

        System.out.println("\n========================================");
        System.out.println("  PROXY SERVICE (STAGE 3) - ACTIVE");
        System.out.println("========================================");
        System.out.println("  ✅ Sync routing: /api/data/sync");
        System.out.println("  ✅ Response wrapper with metadata");
        System.out.println("  ✅ Error handling for unavailable providers");
        System.out.println("  ✅ Health check: /actuator/health");
        System.out.println("========================================\n");
    }
}