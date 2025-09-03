package com.example.event.management.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.db.repository")
@EntityScan(basePackages = "com.db.entities")
@ComponentScan(basePackages = {
    "com.example.event.management.project",
    "com.db"
})
public class EventManagementProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(EventManagementProjectApplication.class, args);
	}
	  

}
