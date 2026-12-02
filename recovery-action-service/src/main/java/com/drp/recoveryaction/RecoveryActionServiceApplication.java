package com.drp.recoveryaction;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;

@SpringBootApplication
@EnableEurekaClient
public class RecoveryActionServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(RecoveryActionServiceApplication.class, args);
    }
}
