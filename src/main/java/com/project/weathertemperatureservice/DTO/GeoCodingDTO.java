package com.project.weathertemperatureservice.DTO;

import java.util.List;

public record GeoCodingDTO(
        List<CityCoordinatesDTO> results
) {
}
