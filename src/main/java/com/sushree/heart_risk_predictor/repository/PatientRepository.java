package com.sushree.heart_risk_predictor.repository;

import com.sushree.heart_risk_predictor.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
