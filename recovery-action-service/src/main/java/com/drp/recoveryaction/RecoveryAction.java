package com.drp.recoveryaction;

import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "recovery_action")
public class RecoveryAction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serviceId;

    @Enumerated(EnumType.STRING)
    private Decision decision;

    private LocalDateTime decidedAt;

    public RecoveryAction(String serviceId, Decision decision) {
        this.serviceId = serviceId;
        this.decision = decision;
        this.decidedAt = LocalDateTime.now();
    }

    public enum Decision {
        ACCEPTED, REJECTED
    }
}
