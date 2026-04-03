package com.zorvyn.assignment;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
        info = @Info(
                title = "Finance Dashboard Backend API",
                version = "1.0",
                description = "Backend system for managing financial records, user roles, and dashboard analytics. Supports role-based access control (Viewer, Analyst, Admin)."
        ),
        servers = {
                @Server(url = "http://localhost:8080", description = "Local Server")
        }
)
@SpringBootApplication
public class ZorvynApplication {

	public static void main(String[] args) {
		SpringApplication.run(ZorvynApplication.class, args);
	}

}
