package com.drp.incidentnotification;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MonitoredService {
    private String id;
    private String name;
    private String endpoint;
    private String status;
}
