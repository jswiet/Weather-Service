package com.project.weathertemperatureservice.service;

import org.springframework.stereotype.Service;

@Service
public class TemperatureCategory {
    
    public String assessTemperatureCategory(double temperature) {
        if (temperature < 0.0) {
            return "Freezing";
        } else if (temperature >= 0 && temperature < 10) {
            return "Cold";
        } else if (temperature >= 10 && temperature < 20) {
            return "Mild";
        } else if (temperature >= 20 && temperature < 30) {
            return "Warm";
        } else {
            return "Hot";
        }
    }
}
