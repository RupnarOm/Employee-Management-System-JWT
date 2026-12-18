package com.example.employee.service;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.employee.dto.LoginRequest;
import com.example.employee.dto.RegisterRequest;
import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;
import com.example.employee.security.JwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final EmployeeRepository repo;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    @Transactional
    public String register(RegisterRequest request) {

        String email = request.getEmail()
                .trim().toLowerCase(Locale.ROOT);

        Employee employee = repo.findByEmail(email)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Invalid registration details"));

        if (!employee.isActive()
                || employee.getPasswordHash() != null
                || !request.getRegistrationCode()
                    .equals(employee.getRegistrationCode())) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Invalid or already used registration code");
        }

        if (request.getPassword()
                .getBytes(StandardCharsets.UTF_8).length > 72) {

            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Password is too long");
        }

        employee.setPasswordHash(
            encoder.encode(request.getPassword()));

        employee.setRegistrationCode(null);

        repo.save(employee);

        return "Registration successful";
    }

    public Map<String, Object> login(LoginRequest request) {

        String email = request.getEmail()
                .trim().toLowerCase(Locale.ROOT);

        Employee employee = repo.findByEmail(email)
                .orElseThrow(() ->
                    new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "Invalid credentials"));

        if (!employee.isActive()
                || employee.getPasswordHash() == null
                || request.getPassword()
                    .getBytes(StandardCharsets.UTF_8).length > 72
                || !encoder.matches(
                    request.getPassword(),
                    employee.getPasswordHash())) {

            throw new ResponseStatusException(
                HttpStatus.UNAUTHORIZED,
                "Invalid credentials or inactive account");
        }

        return jwtService.generateToken(employee);
    }
}