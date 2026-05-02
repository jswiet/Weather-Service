package com.project.weathertemperatureservice.service;

import com.project.weathertemperatureservice.DTO.TemperatureResponseDTO;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class WeatherService {
    
    private final WeatherClient weatherClient;
    private final TemperatureCategory temperatureCategory;
    
    public WeatherService(WeatherClient weatherClient, TemperatureCategory temperatureCategory) {
        this.weatherClient = weatherClient;
        this.temperatureCategory = temperatureCategory;
    }
    
    public Mono<TemperatureResponseDTO> getCurrentTemperatureInWroclaw() {
        return getTemperatureAndCategory();
    }
    
    public Mono<TemperatureResponseDTO> getTemperatureAndCategory() {
        String city = "Wroclaw";
        return weatherClient.getWeatherInWroclaw()
                .map(weather -> {
                    double temperature = weather.current().temperature_2m();
                    String category = temperatureCategory.assessTemperatureCategory(temperature);
                    return new TemperatureResponseDTO(city, temperature, category);
                });
    }
}
