package com.entelens.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Concept (Important)
 * Total records = 30
 * Pages required = 7
 * Records per page = 5
 * 30 ÷ 5 = 6 pages (exact)
 * But UI pagination shows 7 page buttons (1–7)
 * 👉 Spring Boot pagination is 0-based
 * Page 0 → Page 1 (UI)
 * Page 6 → Page 7 (UI)
 */
@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
