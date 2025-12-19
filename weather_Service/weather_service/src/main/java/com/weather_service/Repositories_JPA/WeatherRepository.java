package com.weather_service.Repositories_JPA;


import com.weather_service.Entites_JPA.WeatherData;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface WeatherRepository extends JpaRepository<WeatherData, Long> {
    Optional<WeatherData> findByZone(String zone);
}

