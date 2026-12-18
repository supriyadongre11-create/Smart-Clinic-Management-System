package com.smartclinic.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.smartclinic.entity.Prescription;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
    List<Prescription> findByAppointmentPatientIdOrderByCreatedAtDesc(Long patientId);
    List<Prescription> findByAppointmentId(Long appointmentId);
}