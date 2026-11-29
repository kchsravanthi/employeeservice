
package com.example.employee.service;

import com.example.employee.model.EmployeeEvent;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {

    private final KafkaTemplate<String, EmployeeEvent>
            kafkaTemplate;

    public EmployeeService(
            KafkaTemplate<String, EmployeeEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public String createEmployee(EmployeeEvent employee) {

        kafkaTemplate.send(
                "employee-topic",
                String.valueOf(employee.getEmployeeId()),
                employee
        );

        return "Employee created and event sent to Kafka";
    }
}
