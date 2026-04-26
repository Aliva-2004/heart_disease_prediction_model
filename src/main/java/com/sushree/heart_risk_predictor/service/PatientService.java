package com.sushree.heart_risk_predictor.service;

import java.util.List;

import com.sushree.heart_risk_predictor.exception.PatientNotFoundException;
import com.sushree.heart_risk_predictor.entity.Patient;
import com.sushree.heart_risk_predictor.repository.PatientRepository;
import org.springframework.stereotype.Service;

@Service
public class PatientService {

    private final PatientRepository repository;

    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }

    public Patient savePatient(Patient patient) {

        int score = 0;

        if (patient.getAge() > 50) score += 2;
        if (patient.getBloodPressure() > 140) score += 2;
        if (patient.getCholesterol() > 240) score += 2;
        if (patient.isExerciseAngina()) score += 2;
        if (patient.getFastingBloodSugar() > 120) score += 1;
        if (patient.getMaxHeartRate() < 100) score += 1;

        patient.setRiskScore(score);

        if (score <= 2) {
            patient.setRiskLevel("LOW");
        } else if (score <= 5) {
            patient.setRiskLevel("MEDIUM");
        } else {
            patient.setRiskLevel("HIGH");
        }

        return repository.save(patient);
    }

    public List<Patient> getAllPatients() {
        return repository.findAll();
    }

    public Patient getPatientById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found"));
    }
    public void deletePatientById(Long id) {
        if (!repository.existsById(id)) {
            throw new PatientNotFoundException("Patient not found");
        }
        repository.deleteById(id);
    }
}