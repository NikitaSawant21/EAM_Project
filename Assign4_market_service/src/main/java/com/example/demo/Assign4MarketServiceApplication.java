package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class Assign4MarketServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(Assign4MarketServiceApplication.class, args);
	}

}
