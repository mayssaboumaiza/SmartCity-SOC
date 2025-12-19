package com.weather_service.Entites_JPA;

import jakarta.persistence.*;

@Entity
@Table(name = "compare")
public class CompareData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String zone1;
    private String zone2;
    private String comparison;

    public CompareData() {}
    public CompareData(Long id, String comparison, String zone1, String zone2) {
        this.id = id;
        this.comparison = comparison;
        this.zone1 = zone1;
        this.zone2 = zone2;
    }

    // Getters et Setters
    public Long getId() { return id; }

    public String getZone1() { return zone1; }
    public void setZone1(String zone1) { this.zone1 = zone1; }

    public String getZone2() { return zone2; }
    public void setZone2(String zone2) { this.zone2 = zone2; }

    public String getComparison() { return comparison; }
    public void setComparison(String comparison) { this.comparison = comparison; }
}
