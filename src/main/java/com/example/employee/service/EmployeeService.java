package com.example.employee.service;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.employee.dto.EmployeeRequest;
import com.example.employee.entity.Employee;
import com.example.employee.entity.Role;
import com.example.employee.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository repo;

    @Transactional
    public Map<String, Object> create(
            EmployeeRequest request) {

        String email = request.getEmail()
                .trim().toLowerCase(Locale.ROOT);

        String code = request.getEmployeeCode()
                .trim().toUpperCase(Locale.ROOT);

        if (repo.existsByEmail(email)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Email already exists");
        }

        if (repo.existsByEmployeeCode(code)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Employee code already exists");
        }

        Employee employee = new Employee();

        setDetails(employee, request);

        employee.setRole(Role.EMPLOYEE);
        employee.setActive(true);

        String registrationCode =
                UUID.randomUUID().toString();

        employee.setRegistrationCode(registrationCode);

        repo.save(employee);

        return Map.of(
            "employee", employee,
            "registrationCode", registrationCode
        );
    }

    public List<Employee> getAll() {
        return repo.findAll();
    }

    public Employee getById(Long id) {

        return repo.findById(id)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Employee not found"));
    }

    @Transactional
    public Employee update(
            Long id, EmployeeRequest request) {

        Employee employee = getById(id);

        String email = request.getEmail()
                .trim().toLowerCase(Locale.ROOT);

        String code = request.getEmployeeCode()
                .trim().toUpperCase(Locale.ROOT);

        if (repo.existsByEmailAndIdNot(email, id)) {

            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Email already exists");
        }

        if (repo.existsByEmployeeCodeAndIdNot(code, id)) {

            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Employee code already exists");
        }

        setDetails(employee, request);

        return repo.save(employee);
    }

    @Transactional
    public String deactivate(Long id) {

        Employee employee = getById(id);

        if (!employee.isActive()) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Employee already inactive");
        }

        employee.setActive(false);

        repo.save(employee);

        return "Employee deactivated successfully";
    }

    private void setDetails(
            Employee employee,
            EmployeeRequest request) {

        employee.setEmployeeCode(
            request.getEmployeeCode()
                .trim().toUpperCase(Locale.ROOT));

        employee.setFullName(request.getFullName());

        employee.setEmail(
            request.getEmail()
                .trim().toLowerCase(Locale.ROOT));

        employee.setDepartment(request.getDepartment());
        employee.setDesignation(request.getDesignation());
        employee.setJoiningDate(request.getJoiningDate());
        employee.setSalary(request.getSalary());
    }
}