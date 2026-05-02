package com.project.weathertemperatureservice.DTO;

public record TemperatureResponseDTO(
        String city,
        double temperatureInCelsius,
        String category
) {
}
