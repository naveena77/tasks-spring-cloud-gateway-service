package com.nan.tasks_spring_cloud_gateway_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class TasksSpringCloudGatewayServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(TasksSpringCloudGatewayServiceApplication.class, args);
	}

}
