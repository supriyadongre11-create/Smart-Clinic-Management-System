
package com.smartclinic.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "lab_test_results")
public class LabTestResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "lab_test_id", nullable = false, unique = true)
    private LabTest labTest;

    @NotBlank
    @Column(length = 2000)
    private String result;

    private String resultStatus;
    private LocalDateTime reportedAt = LocalDateTime.now();

    public Long getId() { return id; }
    public LabTest getLabTest() { return labTest; }
    public void setLabTest(LabTest labTest) { this.labTest = labTest; }
    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }
    public String getResultStatus() { return resultStatus; }
    public void setResultStatus(String resultStatus) { this.resultStatus = resultStatus; }
    public LocalDateTime getReportedAt() { return reportedAt; }
}
