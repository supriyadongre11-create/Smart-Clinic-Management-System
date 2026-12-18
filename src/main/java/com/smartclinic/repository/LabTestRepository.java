package com.smartclinic.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.smartclinic.entity.LabTest;

public interface LabTestRepository extends JpaRepository<LabTest, Long> {
    List<LabTest> findByAppointmentDoctorIdOrderByOrderedAtDesc(Long doctorId);
}