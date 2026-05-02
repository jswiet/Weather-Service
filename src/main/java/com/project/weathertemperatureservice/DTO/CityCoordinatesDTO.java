package com.project.weathertemperatureservice.DTO;

public record CityCoordinatesDTO(
        double latitude,
        double longitude,
        String name
) {
}
