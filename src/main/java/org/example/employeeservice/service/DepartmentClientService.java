package org.example.employeeservice.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class DepartmentClientService {

    @Autowired
    private RestTemplate restTemplate;

    @CircuitBreaker(
            name = "departmentService",
            fallbackMethod = "departmentFallback"
    )
    public String getDepartment(int id) {

        System.out.println("Calling Department Service...");

        return restTemplate.getForObject(
                "http://localhost:8082/departments/" + id,
                String.class
        );
    }

    // Fallback method
    public String departmentFallback(int id, Throwable ex) {

        System.out.println("Fallback method called!");
        System.out.println("Exception