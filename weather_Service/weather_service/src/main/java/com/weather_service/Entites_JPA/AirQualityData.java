package com.weather_service.Entites_JPA;

import jakarta.persistence.*;

@Entity
@Table(name = "air_quality")
public class AirQualityData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String zone;
    private int aqi;
    private double no2;
    private double co2;
    private double o3;
    private String status;

    public AirQualityData() {}
    public AirQualityData(Long id, int aqi, float co2, float no2, float o3, String status, String zone) {
        this.id = id;
        this.aqi = aqi;
        this.co2 = co2;
        this.no2 = no2;
        this.o3 = o3;
        this.status = status;
        this.zone = zone;
    }

    // Getters et Setters
    public Long getId() { return id; }

    public String getZone() { return zone; }
    public void setZone(String zone) { this.zone = zone; }

    public int getAqi() { return aqi; }
    public void setAqi(int aqi) { this.aqi = aqi; }

    public double getNo2() { return no2; }
    public void setNo2(double no2) { this.no2 = no2; }

    public double getCo2() { return co2; }
    public void setCo2(double co2) { this.co2 = co2; }

    public double getO3() { return o3; }
    public void setO3(double o3) { this.o3 = o3; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
