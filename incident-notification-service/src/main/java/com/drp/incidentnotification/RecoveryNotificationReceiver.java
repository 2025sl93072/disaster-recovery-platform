package com.drp.incidentnotification;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@RequiredArgsConstructor
public class RecoveryNotificationReceiver {

    @Value("${spring.health-monitor-service.base.url}")
    private String healthMonitorBaseUrl;

    @Value("${spring.service-registry-service.base.url}")
    private String serviceRegistryBaseUrl;

    private final RestTemplate restTemplate;

    public void receiveMessage(String message) {
        log.info("Received recovery notification: {}", message);
        dispatchAlert(message);
    }

    private void dispatchAlert(String message) {
        if (message.contains("ACCEPTED")) {
            String serviceId = message.split(",")[0];
            enrichAndAlert(serviceId);
        } else {
            log.info("[ALERT] Dispatching recovery action for: {}", message);
            log.info("[EMAIL] oncall@company.com — Recovery initiated: {}", message);
            log.info("[SMS]   +91-XXXXXXXXXX — DR triggered for: {}", message);
            log.info("[PUSH]  PagerDuty alert fired for: {}", message);
        }
    }

    private void enrichAndAlert(String serviceId) {
        try {
            ResponseEntity<MonitoredService> svc = restTemplate.getForEntity(
                healthMonitorBaseUrl + "/service/" + serviceId, MonitoredService.class);
            ResponseEntity<Runbook> runbook = restTemplate.getForEntity(
                serviceRegistryBaseUrl + "/runbook/" + serviceId, Runbook.class);
            log.info("[ALERT] Recovery complete — service={}, runbook={}", svc.getBody(), runbook.getBody());
        } catch (Exception e) {
            log.error("Could not enrich alert, sending basic notification: {}", e.getMessage());
            log.info("[ALERT] Recovery complete for serviceId: {}", serviceId);
        }
    }
}
