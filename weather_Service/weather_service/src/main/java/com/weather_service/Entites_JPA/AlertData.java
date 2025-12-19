package com.weather_service.Entites_JPA;

import jakarta.persistence.*;

@Entity
@Table(name = "alert")
public class AlertData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String zone;
    private boolean storm;
    private boolean flood;
    private boolean earthquake;
    private boolean fire;
    private String alertMessage;

    public AlertData() {}
    public AlertData(Long id, String alertMessage, boolean earthquake, boolean fire, boolean flood, boolean storm, String zone) {
        this.id = id;
        this.alertMessage = alertMessage;
        this.earthquake = earthquake;
        this.fire = fire;
        this.flood = flood;
        this.storm = storm;
        this.zone = zone;
    }

    // Getters et Setters
    public Long getId() { return id; }

    public String getZone() { return zone; }
    public void setZone(String zone) { this.zone = zone; }

    public boolean isStorm() { return storm; }
    public void setStorm(boolean storm) { this.storm = storm; }

    public boolean isFlood() { return flood; }
    public void setFlood(boolean flood) { this.flood = flood; }

    public boolean isEarthquake() { return earthquake; }
    public void setEarthquake(boolean earthquake) { this.earthquake = earthquake; }

    public boolean isFire() { return fire; }
    public void setFire(boolean fire) { this.fire = fire; }

    public String getAlertMessage() { return alertMessage; }
    public void setAlertMessage(String alertMessage) { this.alertMessage = alertMessage; }
}
