package com.example.provider.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
@EnableScheduling
public class DataGenerator {

    @Autowired
    private DataService dataService;

    @Value("${data.generation.interval:5000}")
    private long interval;

    private final Random random = new Random();

    @Scheduled(fixedRateString = "${data.generation.interval:5000}")
    public void generateRandomValue() {
        if (dataService.isEnabled()) {
            double randomValue = random.nextDouble() * 100;
            dataService.updateValue(randomValue);
            System.out.println("Generated value: " + randomValue);
        }
    }
}
