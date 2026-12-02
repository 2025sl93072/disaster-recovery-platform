package com.drp.serviceregistry;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "runbook")
public class Runbook {

    @Id
    private String id;

    private String serviceType;
    private String recoveryAction;
    private String oncallTeam;
}
