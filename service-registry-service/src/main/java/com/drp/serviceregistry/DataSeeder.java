package com.drp.serviceregistry;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final RunbookRepository repository;

    public DataSeeder(RunbookRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            repository.save(new Runbook("rb-001", "payment-service",   "RESTART_POD",         "payments-oncall"));
            repository.save(new Runbook("rb-002", "auth-service",      "FAILOVER_TO_REPLICA", "security-oncall"));
            repository.save(new Runbook("rb-003", "inventory-service", "SCALE_UP",            "inventory-oncall"));
            repository.save(new Runbook("rb-004", "notification-svc",  "RESTART_POD",         "platform-oncall"));
        }
    }
}
