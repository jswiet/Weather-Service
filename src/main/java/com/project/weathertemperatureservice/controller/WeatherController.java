package com.project.weathertemperatureservice.controller;

import com.project.weathertemperatureservice.DTO.TemperatureResponseDTO;
import com.project.weathertemperatureservice.service.WeatherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping()
public class WeatherController {
    
    private final WeatherService weatherService;
    public WeatherController(WeatherService weatherService) {
        this.weatherService = weatherService;
    }
    
    @GetMapping("/weather/{city}")
    public Mono<TemperatureResponseDTO> checkWeatherInCity(@PathVariable("city") String city) {
        return weatherService.getCurrentTemperatureAndAssessCategory(city);
    }
    
    @GetMapping()
    public String index(){
        return "Welcome to the Weather Temperature Service! To check the current temperature in a given city, please " +
                "add /weather/{city} to the URL (try with /weather/Ubud to see how pleasant it is in Bali!)";
    }
    
}

