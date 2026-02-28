package com.authserviceoct;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class AuthserviceoctApplication {

	public static void main(String[] args) {
		SpringApplication.run(AuthserviceoctApplication.class, args);
	}

}
