
package com.smartclinic.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.smartclinic.entity.Appointment;
import com.smartclinic.entity.AppointmentStatus;
import com.smartclinic.repository.AppointmentRepository;

@Service
@Transactional
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;

    public AppointmentService(
            AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    // Book a new appointment using the repository
    public Appointment bookAppointment(Appointment appointment) {

        if (appointment == null) {
            throw new IllegalArgumentException(
                    "Appointment cannot be null");
        }

        if (appointment.getAppointmentTime() == null ||
                !appointment.getAppointmentTime().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException(
                    "Appointment date and time must be in the future");
        }

        appointment.setStatus(AppointmentStatus.SCHEDULED);

        return appointmentRepository.save(appointment);
    }

    // Retrieve all appointments for a doctor
    @Transactional(readOnly = true)
    public List<Appointment> getAppointmentsByDoctor(Long doctorId) {

        return appointmentRepository
                .findByDoctorIdOrderByAppointmentTimeAsc(doctorId);
    }

    // Retrieve appointments for a doctor on a specific date
    @Transactional(readOnly = true)
    public List<Appointment> getAppointmentsByDoctorAndDate(
            Long doctorId, LocalDate date) {

        LocalDateTime startDate = date.atStartOfDay();
        LocalDateTime endDate = date.plusDays(1).atStartOfDay();

        return appointmentRepository
                .findByDoctorIdAndAppointmentTimeGreaterThanEqualAndAppointmentTimeLessThanOrderByAppointmentTimeAsc(
                        doctorId, startDate, endDate);
    }

    // Retrieve an appointment by ID
    @Transactional(readOnly = true)
    public Appointment getAppointmentById(Long appointmentId) {

        return appointmentRepository.findById(appointmentId)
                .orElseThrow(() -> new RuntimeException(
                        "Appointment not found: " + appointmentId));
    }

    // Cancel an appointment
    public Appointment cancelAppointment(Long appointmentId) {

        Appointment appointment = getAppointmentById(appointmentId);

        appointment.setStatus(AppointmentStatus.CANCELLED);

        return appointmentRepository.save(appointment);
    }
}
