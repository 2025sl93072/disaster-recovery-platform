package com.drp.failovermanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.EnableEurekaClient;

@SpringBootApplication
@EnableEurekaClient
public class FailoverManagerServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(FailoverManagerServiceApplication.class, args);
    }
}
