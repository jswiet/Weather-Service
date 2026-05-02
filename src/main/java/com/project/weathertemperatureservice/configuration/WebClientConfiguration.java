package com.project.weathertemperatureservice.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfiguration {
    
    @Bean
    public WebClient.Builder webClientBuilder(){
        return WebClient.builder();
    }
    
    @Bean
    public WebClient weatherWebClient(WebClient.Builder builder){
        return builder.baseUrl("https://api.open-meteo.com").build();
    }
    
    @Bean
    public WebClient cityCoordinatesWebClient(WebClient.Builder builder){
        return builder.baseUrl("https://geocoding-api.open-meteo.com").build();
    }
}
