
package com.smartclinic.service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.smartclinic.entity.Doctor;
import com.smartclinic.repository.DoctorRepository;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final TokenService tokenService;
    private final PasswordEncoder passwordEncoder;

    public DoctorService(
            DoctorRepository doctorRepository,
            TokenService tokenService,
            PasswordEncoder passwordEncoder) {

        this.doctorRepository = doctorRepository;
        this.tokenService = tokenService;
        this.passwordEncoder = passwordEncoder;
    }

    // Validate doctor login credentials and return response
    public ResponseEntity<Map<String, Object>> login(
            String email, String password) {

        Map<String, Object> response = new HashMap<>();

        Doctor doctor = doctorRepository.findByEmail(email)
                .orElse(null);

        if (doctor == null
                || !doctor.isActive()
                || !passwordEncoder.matches(
                        password, doctor.getPasswordHash())) {

            response.put("success", false);
            response.put("message", "Invalid email or password");

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(response);
        }

        String token = tokenService.generateToken(
                doctor.getEmail(),
                "DOCTOR",
                doctor.getId());

        response.put("success", true);
        response.put("message", "Doctor login successful");
        response.put("token", token);
        response.put("doctorId", doctor.getId());
        response.put("doctorName", doctor.getFullName());
        response.put("role", "DOCTOR");

        return ResponseEntity.ok(response);
    }

    // Validate authentication token
    public boolean validateToken(String token) {
        return tokenService.validateToken(token)
                && "DOCTOR".equalsIgnoreCase(
                        tokenService.getRoleFromToken(token));
    }

    // Retrieve doctor availability for a specific date
    public Map<String, Object> getDoctorAvailability(
            Long doctorId, LocalDate date) {

        Map<String, Object> response = new HashMap<>();

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found"));

        if (!doctor.isActive()) {
            throw new IllegalArgumentException(
                    "Doctor account is inactive");
        }

        response.put("doctorId", doctor.getId());
        response.put("doctorName", doctor.getFullName());
        response.put("specialization", doctor.getSpecialization());
        response.put("date", date);

        // Availability records can be added through
        // DoctorAvailabilityRepository.
        response.put("availability", new java.util.ArrayList<>());

        return response;
    }
}
