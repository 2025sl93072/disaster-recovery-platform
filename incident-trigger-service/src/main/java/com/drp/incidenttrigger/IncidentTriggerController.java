package com.drp.incidenttrigger;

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
public class IncidentTriggerController {

    private final RabbitTemplate rabbitTemplate;
    private final IncidentEventRepository incidentEventRepository;

    @PostMapping("/trigger-incident/{serviceId}")
    public HttpStatus triggerIncident(@PathVariable String serviceId) {
        log.info("Incident detected for service: {}", serviceId);
        IncidentEvent event = new IncidentEvent(serviceId);
        try {
            rabbitTemplate.convertAndSend("incident-event-exchange", "incident.event.type", serviceId);
            event.setStatus(IncidentEvent.IncidentStatus.PUBLISHED);
        } catch (AmqpException e) {
            log.error("Failed to publish incident event: {}", e.getMessage());
            event.setStatus(IncidentEvent.IncidentStatus.FAILED);
            incidentEventRepository.save(event);
            return HttpStatus.SERVICE_UNAVAILABLE;
        }
        incidentEventRepository.save(event);
        return HttpStatus.OK;
    }

    @GetMapping("/incidents")
    public List<IncidentEvent> getAllIncidents() {
        return incidentEventRepository.findAll();
    }

    @GetMapping("/incidents/{serviceId}")
    public List<IncidentEvent> getIncidentsByService(@PathVariable String serviceId) {
        return incidentEventRepository.findByServiceId(serviceId);
    }

    @GetMapping("/health")
    public String health() {
        return "UP";
    }
}
