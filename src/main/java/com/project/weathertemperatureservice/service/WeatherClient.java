package com.project.weathertemperatureservice.service;

import com.project.weathertemperatureservice.DTO.WeatherDTO;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class WeatherClient {
    private final WebClient webClient;
    
    public WeatherClient(@Qualifier("weatherWebClient") WebClient webClient) {
        this.webClient = webClient;
    }
        
        public Mono<WeatherDTO> getWeather(double latitude, double longitude){
            return webClient.get()
                    .uri("/v1/forecast?latitude={latitude}&longitude={longitude}&current=temperature_2m", latitude,
                            longitude)
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, error ->
                         Mono.error(new RuntimeException("This is error from WeatherClient: " + error.statusCode())))
                    .bodyToMono(WeatherDTO.class);
    }
}
