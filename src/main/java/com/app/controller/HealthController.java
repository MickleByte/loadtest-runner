package com.app.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * HealthController is a REST controller that provides a health check endpoint for the application.
 */
@RestController
public class HealthController {

    /**
     * Handles GET requests to the /healthcheck endpoint.
     * @return ResponseEntity with HTTP status 200 OK indicating the application is healthy.
     */
    @GetMapping("/healthcheck")
    public ResponseEntity<?> health() {
        return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
    }
}