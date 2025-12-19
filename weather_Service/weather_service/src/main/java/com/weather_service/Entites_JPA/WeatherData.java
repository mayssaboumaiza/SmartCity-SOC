package com.weather_service.Entites_JPA;

import jakarta.persistence.*;

@Entity
@Table(name = "weather")
public class WeatherData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String zone;
    private double temperature;
    private double humidity;
    private double windSpeed;
    private boolean isRaining;
    private String summary;

    public WeatherData() {}
    public WeatherData(Long id, float humidity, boolean isRaining, String summary, float temperature, float windSpeed, String zone) {
        this.id = id;
        this.humidity = humidity;
        this.isRaining = isRaining;
        this.summary = summary;
        this.temperature = temperature;
        this.windSpeed = windSpeed;
        this.zone = zone;
    }

    // Getters et Setters
    public Long getId() { return id; }

    public String getZone() { return zone; }
    public void setZone(String zone) { this.zone = zone; }

    public double getTemperature() { return temperature; }
    public void setTemperature(double temperature) { this.temperature = temperature; }

    public double getHumidity() { return humidity; }
    public void setHumidity(double humidity) { this.humidity = humidity; }

    public double getWindSpeed() { return windSpeed; }
    public void setWindSpeed(double windSpeed) { this.windSpeed = windSpeed; }

    public boolean isRaining() { return isRaining; }
    public void setRaining(boolean raining) { isRaining = raining; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
}
