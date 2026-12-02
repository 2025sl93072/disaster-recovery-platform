package com.drp.incidentnotification;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Runbook {
    private String id;
    private String serviceType;
    private String recoveryAction;
    private String oncallTeam;
}
