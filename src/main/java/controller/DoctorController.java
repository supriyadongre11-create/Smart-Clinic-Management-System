
package com.smartclinic.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartclinic.service.DoctorService;

@RestController
@RequestMapping("/api")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    @GetMapping("/availability/{user}/{doctorId}/{date}/{token}")
    public ResponseEntity<Map<String, Object>> getDoctorAvailability(
            @PathVariable String user,
            @PathVariable Long doctorId,
            @PathVariable
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
            @PathVariable String token) {

        Map<String, Object> response = new HashMap<>();

        try {
            // Validate the authentication token
            if (token == null || token.isBlank()
                    || !doctorService.validateToken(token)) {

                response.put("success", false);
                response.put("message", "Invalid or expired token");

                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(response);
            }

            // Validate user role
            if (!"DOCTOR".equalsIgnoreCase(user)) {
                response.put("success", false);
                response.put("message", "Access denied. Invalid user role.");

                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(response);
            }

            // Retrieve doctor availability
            Object availability =
                    doctorService.getDoctorAvailability(doctorId, date);

            response.put("success", true);
            response.put("message", "Doctor availability retrieved successfully");
            response.put("user", user);
            response.put("doctorId", doctorId);
            response.put("date", date);
            response.put("data", availability);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Unable to retrieve doctor availability");

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(response);
        }
    }
}

