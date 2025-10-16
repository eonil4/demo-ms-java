package com.demo.microservice;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(
    info = @Info(
        title = "Demo Microservice API",
        version = "1.0.0",
        description = "A simple Spring Boot microservice with health endpoint and Swagger documentation",
        contact = @Contact(
            name = "Demo Team",
            email = "demo@example.com"
        ),
        license = @License(
            name = "MIT License",
            url = "https://opensource.org/licenses/MIT"
        )
    )
)
public class DemoMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoMicroserviceApplication.class, args);
    }
}
