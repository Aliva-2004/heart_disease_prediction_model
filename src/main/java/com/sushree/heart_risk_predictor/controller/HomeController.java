package com.sushree.heart_risk_predictor.controller;

import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.sushree.heart_risk_predictor.entity.Patient;
import com.sushree.heart_risk_predictor.service.PatientService;
import org.springframework.web.bind.annotation.DeleteMapping;


@Controller
public class HomeController {
    private final PatientService patientService;

    public HomeController(PatientService patientService) {
        this.patientService = patientService;
    }


    @GetMapping("/")
    public String homePage() {
        return "index";
    }
    @GetMapping("/hello")
    @ResponseBody
    public String hello() {
        return "Hello Sushree, Spring Boot is running!";
    }

    @GetMapping("/test")
    @ResponseBody
    public String test() {
        return "Test API is working successfully!";
    }

    @PostMapping("/patients")
    @ResponseBody
    public Patient savePatient(@RequestBody Patient patient) {
        return patientService.savePatient(patient);
    }

    @GetMapping("/patients")
    @ResponseBody
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/patients/{id}")
    @ResponseBody
    public Patient getPatientById(@PathVariable Long id) {
        return patientService.getPatientById(id);
    }

    @DeleteMapping("/patients/{id}")
    @ResponseBody
    public String deletePatientById(@PathVariable Long id) {
        patientService.deletePatientById(id);
        return "Patient deleted successfully";
    }
}