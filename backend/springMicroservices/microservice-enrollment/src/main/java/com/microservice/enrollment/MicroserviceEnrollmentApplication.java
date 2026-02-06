package com.microservice.enrollment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class MicroserviceEnrollmentApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroserviceEnrollmentApplication.class, args);
	}

}
