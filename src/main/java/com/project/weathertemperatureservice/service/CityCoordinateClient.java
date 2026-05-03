package com.project.weathertemperatureservice.service;

import com.project.weathertemperatureservice.DTO.GeoCodingDTO;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class CityCoordinateClient {
    
    private final WebClient webClient;
    
    public CityCoordinateClient(@Qualifier("cityCoordinatesWebClient") WebClient webClient) {
        this.webClient = webClient;
    }
    
    public Mono<GeoCodingDTO> getCityCoordinatesAPI(String city){
        return webClient.get()
                        .uri("/v1/search?name={city}&count=1&language=en&format=json", city)
                        .retrieve()
                        .onStatus(HttpStatusCode::isError, error ->
                                Mono.error(new RuntimeException("This is error from CityCoordinateClient: " + error.statusCode())))
                        .bodyToMono(GeoCodingDTO.class);
    }
}
