package com.healthrisk.api;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/health")
public class HealthRiskController {

    @PostMapping("/assess")
    public RiskAssessment assessRisk(@RequestBody HealthData healthData) {
        // Basic risk calculation logic
        double riskScore = calculateRisk(healthData);
        return new RiskAssessment(riskScore, generateRecommendations(riskScore));
    }

    private double calculateRisk(HealthData data) {
        double risk = 0.0;
        if (data.age() > 40) risk += 0.2;
        if (data.bmi() > 25) risk += 0.3;
        if (data.smokingStatus()) risk += 0.4;
        return Math.min(risk, 1.0);
    }

    private String generateRecommendations(double riskScore) {
        if (riskScore > 0.7) return "High risk - Schedule immediate health screening";
        if (riskScore > 0.4) return "Moderate risk - Consider lifestyle changes";
        return "Low risk - Maintain current health habits";
    }
}

record HealthData(int age, double bmi, boolean smokingStatus, String activityLevel) {}
record RiskAssessment(double riskScore, String recommendations) {}
