package com.weather_service.Repositories_JPA;


import com.weather_service.Entites_JPA.AirQualityData;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AirQualityRepository extends JpaRepository<AirQualityData, Long> {
    Optional<AirQualityData> findByZone(String zone);
}

