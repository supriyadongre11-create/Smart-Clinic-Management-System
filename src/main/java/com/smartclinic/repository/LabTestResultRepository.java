package com.smartclinic.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.smartclinic.entity.LabTestResult;

public interface LabTestResultRepository extends JpaRepository<LabTestResult, Long> {
    Optional<LabTestResult> findByLabTestId(Long labTestId);
}