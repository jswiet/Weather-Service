package com.project.weathertemperatureservice;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.project.weathertemperatureservice.DTO.TemperatureResponseDTO;
import com.project.weathertemperatureservice.service.WeatherService;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;

public class Lambda implements RequestHandler<String, TemperatureResponseDTO> {
    
    private static final ApplicationContext context = SpringApplication.run(WeatherTemperatureServiceApplication.class);
    private final WeatherService weatherService = context.getBean(WeatherService.class);
    
    @Override
    public TemperatureResponseDTO handleRequest(String city, Context context) {
        return weatherService.getCurrentTemperatureAndAssessCategory(city).block();
    }
}
