package org.example.employeeservice.service;

import org.example.employeeservice.entity.Employee;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public KafkaProducerService(
            KafkaTemplate<String, String> kafkaTemplate,
            ObjectMapper objectMapper) {

        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    public void sendEmployee(Employee employee) {

        try {
            String message =
                    objectMapper.writeValueAsString(employee);

            kafkaTemplate.send(
                    "empserv-topic",
                    String.valueOf(employee.getId()),
                    message
            );

            System.out.println(
                    "Message sent to Kafka: " + message);

        } catch (JsonProcessingException e) {
            throw new RuntimeException(
                    "Unable to convert employee to JSON", e);
        }
    }
}