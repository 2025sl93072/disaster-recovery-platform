package com.drp.healthmonitor;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final MonitoredServiceRepository repository;

    public DataSeeder(MonitoredServiceRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            repository.save(new MonitoredService("svc-001", "payment-service",   "http://payment-service:8080/actuator/health",   "UP"));
            repository.save(new MonitoredService("svc-002", "auth-service",      "http://auth-service:8080/actuator/health",      "UP"));
            repository.save(new MonitoredService("svc-003", "inventory-service", "http://inventory-service:8080/actuator/health", "DOWN"));
            repository.save(new MonitoredService("svc-004", "notification-svc",  "http://notification-svc:8080/actuator/health",  "DEGRADED"));
        }
    }
}
