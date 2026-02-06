package com.rohitkunta.service_registry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer // marks this application as a specialized Eureka server
                    // registry in SpringBoot

/**
 * Run this application file as Java Application and navigate to
 * http://localhost:8761/ to view the service registry running.
 */
public class ServiceRegistryApplication {

    public static void main ( final String[] args ) {
        SpringApplication.run( ServiceRegistryApplication.class, args );
    }

}
