package com.project.weathertemperatureservice.service;

import com.project.weathertemperatureservice.DTO.WeatherDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class WeatherClient {
    private final WebClient webClient;
    
    public WeatherClient(WebClient webClient) {
        this.webClient = webClient;
    }
        
        public Mono<WeatherDTO> getWeatherInWroclaw(){
            return webClient.get()
                    .uri("/v1/forecast?latitude=51.1&longitude=17.0333&current=temperature_2m")
                    .retrieve()
                    .bodyToMono(WeatherDTO.class);
    }
}
