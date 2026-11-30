package org.example.employeeservice.controller;

import org.example.employeeservice.entity.Employee;
import org.example.employeeservice.service.DepartmentClientService;
import org.example.employeeservice.service.KafkaProducerService;

import org.springframework.web.bind.annotation.*;

//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final KafkaProducerService producerService;
    private final DepartmentClientService departmentClientService;

    private static final Logger logger =
            LogManager.getLogger(EmployeeController.class);

//    private static final Logger logger=LoggerFactory.getLogger(EmployeeController.class);

    public EmployeeController(
            KafkaProducerService producerService,
            DepartmentClientService departmentClientService) {

        this.producerService = producerService;
        this.departmentClientService = departmentClientService;
    }

    // ================= CREATE EMPLOYEE =================

    @PostMapping
    public String createEmployee(@RequestBody Employee employee) {
        logger.info("Inside create Employee");
        System.out.println("Employee received data: " + employee);

        // Publish employee event to Kafka
        producerService.sendEmployee(employee);

        return "Employee event published to Kafka successfully!";
    }
    @PostMapping("/saveEmp")
    public String saveEmployee(@RequestBody Employee employee) {
      logger.info("Inside saveEmployee data....");

        logger.debug("employee object received from request :{}", employee);
        return "employee saved";


        // Publish employee event to Kafka

    }

    // ================= GET EMPLOYEE =================

    @GetMapping("/{id}")
    public String getEmployee(@PathVariable int id) {
logger.info("In side getEmployee");
        System.out.println("Employee Controller called");

        // Calling DepartmentClientService
        // Retry and Circuit Breaker are handled in the service class
        String department =
                departmentClientService.getDepartment(10);

        return "Employee ID: " + id
                + " | Employee Name: Chaitanya"
                + " | Department: " + department;
    }
}