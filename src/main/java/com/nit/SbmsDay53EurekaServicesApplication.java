package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class SbmsDay53EurekaServicesApplication {

	public static void main(String[] args) {
		SpringApplication.run(SbmsDay53EurekaServicesApplication.class, args);
	}

}
