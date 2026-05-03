package com.project.weathertemperatureservice.service;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class TemperatureCategoryTest {
    private final TemperatureCategory temperatureCategory = new TemperatureCategory();
    
    @ParameterizedTest
    @CsvSource(
            {
                    "-20, Freezing",
                    "-1.2, Freezing",
                    "0, Cold",
                    "9.5, Cold",
                    "10, Mild",
                    "19.8, Mild",
                    "20, Warm",
                    "29.1, Warm",
                    "30, Hot",
                    "49.11, Hot"
            })
    void canAssessTemperatureCategory(double temperature, String category) {
        //when
        String actual = temperatureCategory.assessTemperatureCategory(temperature);
        //then
        assertThat(actual).isEqualTo(category);
    }
}