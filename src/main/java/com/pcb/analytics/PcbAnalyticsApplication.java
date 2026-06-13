package com.pcb.analytics;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Pakistan Cricket Team Data Analysis application.
 *
 * This Spring Boot application provides CRUD operations and statistical
 * analysis endpoints for Pakistan cricket players, matches, and
 * batting/bowling performances.
 */
@SpringBootApplication
public class PcbAnalyticsApplication {

    public static void main(String[] args) {
        SpringApplication.run(PcbAnalyticsApplication.class, args);
    }
}
