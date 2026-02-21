package com.example.provider.service;

import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class DataService {

    private final AtomicReference<Double> currentValue = new AtomicReference<>(0.0);
    private final AtomicBoolean enabled = new AtomicBoolean(true);

    public Double getCurrentValue() {
        return currentValue.get();
    }

    public void updateValue(Double value) {
        currentValue.set(value);
    }

    public boolean isEnabled() {
        return enabled.get();
    }

    public void setEnabled(boolean enabled) {
        this.enabled.set(enabled);
    }

    public void toggleService() {
        this.enabled.set(!this.enabled.get());
    }
}
