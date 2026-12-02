package com.drp.healthmonitor;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "monitored_service")
public class MonitoredService {

    @Id
    private String id;

    private String name;
    private String endpoint;
    private String status;
}
