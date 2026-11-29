package org.example.employeeservice.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

import io.github.resilience4j.retry.annotation.Retry;

@Service
public class DepartmentClientService {

    private final RestTemplate restTemplate;

    public DepartmentClientService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }
    @CircuitBreaker(name = "departmentService")
    @Retry(name = "departmentService", fallbackMethod = "departmentFallback")
    public String getDepartment(int departmentId) {

        String url = "http://localhost:8081/departments/" + departmentId;

        System.out.println("Calling Department Service...");
        System.out.println("Attempting URL: " + url);

        String response = restTemplate.getForObject(
                url,
                String.class
        );

        System.out.println("Department Response: " + response);

        return response;
    }

    // FALLBACK
    public String departmentFallback(
            int departmentId,
            Throwable exception) {

        System.out.println("***********************************");
        System.out.println("FALLBACK METHOD CALLED!");
        System.out.println("Department ID: " + departmentId);
        System.out.println("Exception: " + exception.getMessage());
        System.out.println("***********************************");

        return "FALLBACK: Department Service is DOWN!"
                + " Department ID: " + departmentId;
    }
}