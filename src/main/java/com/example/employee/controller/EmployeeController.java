package com.example.employee.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employee.dto.EmployeeRequest;
import com.example.employee.entity.Employee;
import com.example.employee.service.EmployeeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService service;

    // Create Employee
    @PostMapping
    public ResponseEntity<Map<String, Object>> create(
            @Valid @RequestBody EmployeeRequest request) {

        return ResponseEntity.status(201)
                .body(service.create(request));
    }

    // Get All Employees
    @GetMapping
    public List<Employee> getAll() {

        return service.getAll();
    }

    // Get Employee By ID
    @GetMapping("/{id}")
    public Employee getById(@PathVariable Long id) {

        return service.getById(id);
    }

    // Update Employee
    @PutMapping("/{id}")
    public Employee update(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeRequest request) {

        return service.update(id, request);
    }

    // Deactivate Employee
    @PatchMapping("/{id}/deactivate")
    public String deactivate(@PathVariable Long id) {

        return service.deactivate(id);
    }

    // View Own Profile
    @GetMapping("/me")
    public Employee myProfile(Authentication auth) {

        Long id = Long.valueOf(auth.getName());

        return service.getById(id);
    }
}