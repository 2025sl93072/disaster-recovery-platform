package com.drp.recoveryaction;

import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@RestController
@Slf4j
@AllArgsConstructor
public class RecoveryActionController {

    private final RabbitTemplate rabbitTemplate;
    private final RecoveryActionRepository recoveryActionRepository;

    @PostMapping("/accept-recovery/{serviceId}")
    public HttpStatus acceptRecovery(@PathVariable String serviceId) {
        log.info("Recovery action ACCEPTED for service: {}", serviceId);
        RecoveryAction action = new RecoveryAction(serviceId, RecoveryAction.Decision.ACCEPTED);
        try {
            rabbitTemplate.convertAndSend("recovery-notification-exchange", "recovery.notification.type", "ACCEPTED," + serviceId);
        } catch (AmqpException e) {
            log.error("Failed to publish acceptance: {}", e.getMessage());
            recoveryActionRepository.save(action);
            return HttpStatus.SERVICE_UNAVAILABLE;
        }
        recoveryActionRepository.save(action);
        return HttpStatus.OK;
    }

    @PostMapping("/reject-recovery/{serviceId}")
    public HttpStatus rejectRecovery(@PathVariable String serviceId) {
        log.info("Recovery action REJECTED for service: {}, re-queuing incident", serviceId);
        RecoveryAction action = new RecoveryAction(serviceId, RecoveryAction.Decision.REJECTED);
        try {
            rabbitTemplate.convertAndSend("incident-event-exchange", "incident.event.type", serviceId);
        } catch (AmqpException e) {
            log.error("Failed to re-queue incident: {}", e.getMessage());
            recoveryActionRepository.save(action);
            return HttpStatus.SERVICE_UNAVAILABLE;
        }
        recoveryActionRepository.save(action);
        return HttpStatus.OK;
    }

    @GetMapping("/recovery-actions")
    public List<RecoveryAction> getAllActions() {
        return recoveryActionRepository.findAll();
    }

    @GetMapping("/recovery-actions/{serviceId}")
    public List<RecoveryAction> getActionsByService(@PathVariable String serviceId) {
        return recoveryActionRepository.findByServiceId(serviceId);
    }

    @GetMapping("/health")
    public String health() {
        return "UP";
    }
}
