package com.drp.healthmonitor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HealthMonitorController {

    private final MonitoredServiceRepository repository;

    public HealthMonitorController(MonitoredServiceRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/service/{id}")
    public ResponseEntity<MonitoredService> getService(@PathVariable String id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/services")
    public List<MonitoredService> getAllServices() {
        return repository.findAll();
    }

    @PostMapping("/service")
    public MonitoredService createService(@RequestBody MonitoredService service) {
        return repository.save(service);
    }

    @PutMapping("/service/{id}/status")
    public ResponseEntity<MonitoredService> updateStatus(@PathVariable String id, @RequestParam String status) {
        return repository.findById(id).map(svc -> {
            svc.setStatus(status);
            return ResponseEntity.ok(repository.save(svc));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/health")
    public String health() {
        return "UP";
    }
}
