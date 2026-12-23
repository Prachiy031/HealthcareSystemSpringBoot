package com.healthcaresystem.doctorservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

import com.healthcaresystem.doctorservice.config.KeycloakAdminConfig;

@SpringBootApplication
@EnableConfigurationProperties(KeycloakAdminConfig.class)  /* Reads keycloak admin config properties */
public class DoctorserviceApplication {

	public static void main(String[] args) {
		SpringApplication.run(DoctorserviceApplication.class, args);
	}
	
}
