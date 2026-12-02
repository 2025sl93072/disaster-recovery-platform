package com.drp.incidenttrigger;

import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "incident_event")
public class IncidentEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serviceId;

    @Enumerated(EnumType.STRING)
    private IncidentStatus status;

    private LocalDateTime triggeredAt;

    public IncidentEvent(String serviceId) {
        this.serviceId = serviceId;
        this.status = IncidentStatus.TRIGGERED;
        this.triggeredAt = LocalDateTime.now();
    }

    public enum IncidentStatus {
        TRIGGERED, PUBLISHED, FAILED
    }
}
