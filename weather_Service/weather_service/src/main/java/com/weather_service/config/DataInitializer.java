package com.weather_service.config;

import com.weather_service.Entites_JPA.AirQualityData;
import com.weather_service.Entites_JPA.AlertData;
import com.weather_service.Entites_JPA.CompareData;
import com.weather_service.Entites_JPA.WeatherData;
import com.weather_service.Repositories_JPA.AirQualityRepository;
import com.weather_service.Repositories_JPA.AlertRepository;
import com.weather_service.Repositories_JPA.CompareRepository;
import com.weather_service.Repositories_JPA.WeatherRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(
            AirQualityRepository airQualityRepository,
            AlertRepository alertRepository,
            CompareRepository compareRepository,
            WeatherRepository weatherRepository
    ) {
        return args -> {
            if (airQualityRepository.count() == 0) {
                AirQualityData aq1 = new AirQualityData(null, 50, 0.03f, 0.01f, 0.02f, "Good", "Zone A");
                AirQualityData aq2 = new AirQualityData(null, 120, 0.06f, 0.03f, 0.04f, "Moderate", "Zone B");
                airQualityRepository.save(aq1);
                airQualityRepository.save(aq2);
            }

            if (alertRepository.count() == 0) {
                AlertData alert1 = new AlertData(null, "Flood warning", false, false, true, false, "Zone A");
                AlertData alert2 = new AlertData(null, "Storm warning", false, false, false, true, "Zone B");
                alertRepository.save(alert1);
                alertRepository.save(alert2);
            }

            if (compareRepository.count() == 0) {
                CompareData cmp1 = new CompareData(null, "Temperature difference", "Zone A", "Zone B");
                CompareData cmp2 = new CompareData(null, "Humidity difference", "Zone B", "Zone C");
                compareRepository.save(cmp1);
                compareRepository.save(cmp2);
            }

            if (weatherRepository.count() == 0) {
                WeatherData w1 = new WeatherData(null, 25.0f, false, "Sunny", 30.0f, 5.0f, "Zone A");
                WeatherData w2 = new WeatherData(null, 80.0f, true, "Rainy", 22.0f, 10.0f, "Zone B");
                weatherRepository.save(w1);
                weatherRepository.save(w2);
            }

            System.out.println("✅ Database has been initialized with sample data!");
        };
    }}
