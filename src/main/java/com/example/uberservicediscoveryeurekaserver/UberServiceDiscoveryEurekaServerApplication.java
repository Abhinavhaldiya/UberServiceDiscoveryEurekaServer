package com.example.uberservicediscoveryeurekaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class UberServiceDiscoveryEurekaServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(UberServiceDiscoveryEurekaServerApplication.class, args);
    }

}
