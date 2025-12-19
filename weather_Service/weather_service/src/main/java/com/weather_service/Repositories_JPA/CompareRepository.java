package com.weather_service.Repositories_JPA;


import com.weather_service.Entites_JPA.CompareData;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CompareRepository extends JpaRepository<CompareData, Long> {
    Optional<CompareData> findByZone1AndZone2(String zone1, String zone2);
}

