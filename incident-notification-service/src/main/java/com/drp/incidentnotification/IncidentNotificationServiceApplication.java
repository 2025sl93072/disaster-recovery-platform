package com.drp.incidentnotification;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;

@SpringBootApplication
@EnableEurekaClient
public class IncidentNotificationServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(IncidentNotificationServiceApplication.class, args);
    }
}
