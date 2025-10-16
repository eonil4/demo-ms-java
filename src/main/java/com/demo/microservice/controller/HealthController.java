package com.demo.microservice.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "Health", description = "Health check endpoints")
public class HealthController {

    @GetMapping("/health")
    @Operation(
        summary = "Health check endpoint",
        description = "Returns the health status of the microservice"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Service is healthy"),
        @ApiResponse(responseCode = "500", description = "Service is unhealthy")
    })
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> healthStatus = new HashMap<>();
        healthStatus.put("status", "UP");
        healthStatus.put("timestamp", LocalDateTime.now());
        healthStatus.put("service", "demo-microservice");
        healthStatus.put("version", "1.0.0");
        
        return ResponseEntity.ok(healthStatus);
    }

    @GetMapping("/health/ready")
    @Operation(
        summary = "Readiness check endpoint",
        description = "Returns the readiness status of the microservice"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Service is ready"),
        @ApiResponse(responseCode = "503", description = "Service is not ready")
    })
    public ResponseEntity<Map<String, Object>> readiness() {
        Map<String, Object> readinessStatus = new HashMap<>();
        readinessStatus.put("status", "READY");
        readinessStatus.put("timestamp", LocalDateTime.now());
        readinessStatus.put("service", "demo-microservice");
        
        return ResponseEntity.ok(readinessStatus);
    }

    @GetMapping("/health/live")
    @Operation(
        summary = "Liveness check endpoint",
        description = "Returns the liveness status of the microservice"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Service is alive"),
        @ApiResponse(responseCode = "500", description = "Service is not alive")
    })
    public ResponseEntity<Map<String, Object>> liveness() {
        Map<String, Object> livenessStatus = new HashMap<>();
        livenessStatus.put("status", "ALIVE");
        livenessStatus.put("timestamp", LocalDateTime.now());
        livenessStatus.put("service", "demo-microservice");
        
        return ResponseEntity.ok(livenessStatus);
    }
}
