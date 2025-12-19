package com.weather_service.Repositories_JPA;


import com.weather_service.Entites_JPA.AlertData;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AlertRepository extends JpaRepository<AlertData, Long> {
    Optional<AlertData> findByZone(String zone);
}

