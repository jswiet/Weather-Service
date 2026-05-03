package com.project.weathertemperatureservice.service;

import com.project.weathertemperatureservice.DTO.CityCoordinatesDTO;
import com.project.weathertemperatureservice.DTO.TemperatureResponseDTO;
import com.project.weathertemperatureservice.exception.CityNotFound;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class WeatherService {
    
    private final WeatherClient weatherClient;
    private final TemperatureCategory temperatureCategory;
    private final CityCoordinateClient cityCoordinateClient;
    
    public WeatherService(WeatherClient weatherClient, TemperatureCategory temperatureCategory, CityCoordinateClient cityCoordinateClient) {
        this.weatherClient = weatherClient;
        this.temperatureCategory = temperatureCategory;
        this.cityCoordinateClient = cityCoordinateClient;
    }
    
    public Mono<TemperatureResponseDTO> getCurrentTemperatureAndAssessCategory(String city) {
        return getCoordinatesForCity(city)
                .flatMap(cityCoordinatesDTO -> {
                    if (!cityCoordinatesDTO.name().equals(city)) {
                        return Mono.error(new CityNotFound("This error comes from " +
                                "getCurrentTemperatureAndAssessCategory(). Your city "+city+" was not found. " +
                                "Instead, "+ cityCoordinatesDTO.name()+" was found."));
                    }

                    return weatherClient.getWeather(cityCoordinatesDTO.latitude(), cityCoordinatesDTO.longitude())
                                        .map(weatherDTO -> {
                                            double temperature = weatherDTO.current().temperature_2m();
                                            String category = assessTemperatureCategory(temperature);
                                            return new TemperatureResponseDTO(cityCoordinatesDTO.name(), temperature, category);
                                        });
                });
    }
    
    public String assessTemperatureCategory(double temperature) {
        return temperatureCategory.assessTemperatureCategory(temperature);
    }
    
    public Mono<CityCoordinatesDTO> getCoordinatesForCity(String city) {
        return cityCoordinateClient.getCityCoordinatesAPI(city)
                                   .map((geoCodingDTO -> {
                                       if (geoCodingDTO.results() == null || geoCodingDTO.results().isEmpty()) {
                                       throw new CityNotFound("This error comes from getCoordinatesForCity(). City: "+city+" not found.");
                                   }
                                       CityCoordinatesDTO coordinates = geoCodingDTO.results().getFirst();
                                       return new CityCoordinatesDTO(coordinates.latitude(), coordinates.longitude(),
                                               coordinates.name());
                                   }));
    }
}
