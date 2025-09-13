package com.example.servicediscoveryfeb25;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class ServiceDiscoveryFeb25Application {

    public static void main(String[] args) {
        SpringApplication.run(ServiceDiscoveryFeb25Application.class, args);
    }

}
