package com.sushree.heart_risk_predictor.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private int age;
    private String gender;
    private int bloodPressure;
    private int cholesterol;
    private int maxHeartRate;
    private boolean exerciseAngina;
    private int riskScore;
    private String riskLevel;

    private int fastingBloodSugar;
    private int oldPeak;

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public int getBloodPressure() {
        return bloodPressure;
    }

    public void setBloodPressure(int bloodPressure) {
        this.bloodPressure = bloodPressure;
    }

    public int getCholesterol() {
        return cholesterol;
    }

    public void setCholesterol(int cholesterol) {
        this.cholesterol = cholesterol;
    }

    public int getMaxHeartRate() {
        return maxHeartRate;
    }

    public void setMaxHeartRate(int maxHeartRate) {
        this.maxHeartRate = maxHeartRate;
    }

    public boolean isExerciseAngina() {
        return exerciseAngina;
    }

    public void setExerciseAngina(boolean exerciseAngina) {
        this.exerciseAngina = exerciseAngina;
    }

    public int getFastingBloodSugar() {
        return fastingBloodSugar;
    }

    public void setFastingBloodSugar(int fastingBloodSugar) {
        this.fastingBloodSugar = fastingBloodSugar;
    }

    public int getOldPeak() {
        return oldPeak;
    }

    public void setOldPeak(int oldPeak) {
        this.oldPeak = oldPeak;
    }

    public int getRiskScore() {
        return riskScore;
    }

    public void setRiskScore(int riskScore) {
        this.riskScore = riskScore;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }
}