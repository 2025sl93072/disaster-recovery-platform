package com.drp.failovermanager;

import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@RequiredArgsConstructor
public class IncidentEventReceiver {

    @Value("${spring.service-registry-service.base.url}")
    private String serviceRegistryBaseUrl;

    private final RabbitTemplate rabbitTemplate;
    private final RestTemplate restTemplate;

    public void receiveMessage(String serviceId) {
        log.info("Received incident event for serviceId: {}", serviceId);
        assignRecoveryRunbook(serviceId);
    }

    private void assignRecoveryRunbook(String serviceId) {
        log.info("Looking up recovery runbook for service: {}", serviceId);
        try {
            ResponseEntity<Runbook[]> response = restTemplate.getForEntity(
                serviceRegistryBaseUrl + "/runbooks", Runbook[].class);
            Runbook[] runbooks = response.getBody();
            String enrichedMessage = serviceId;
            if (runbooks != null) {
                for (Runbook runbook : runbooks) {
                    if (runbook.getServiceType().equalsIgnoreCase(serviceId)) {
                        enrichedMessage = serviceId + ", runbook=" + runbook.toString();
                        break;
                    }
                }
            }
            publishRecoveryNotification(enrichedMessage);
        } catch (Exception e) {
            log.error("Circuit breaker scenario — service-registry unreachable: {}", e.getMessage());
            publishRecoveryNotification(serviceId + ", runbook=DEFAULT_RESTART");
        }
    }

    private void publishRecoveryNotification(String message) {
        log.info("Publishing recovery notification: {}", message);
        try {
            rabbitTemplate.convertAndSend("recovery-notification-exchange", "recovery.notification.type", message);
        } catch (AmqpException e) {
            log.error("Failed to publish recovery notification: {}", e.getMessage());
        }
    }
}
