package org.example.apigateway.DTOs;


import java.time.LocalDate;
import java.time.LocalTime;

public class ScheduleDTO {
    private Long id;
    private LineDTO line;
    private StopDTO stop;
    private LocalTime arrivalTime;
    private LocalDate date;

    // Getters / Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LineDTO getLine() { return line; }
    public void setLine(LineDTO line) { this.line = line; }

    public StopDTO getStop() { return stop; }
    public void setStop(StopDTO stop) { this.stop = stop; }

    public LocalTime getArrivalTime() { return arrivalTime; }
    public void setArrivalTime(LocalTime arrivalTime) { this.arrivalTime = arrivalTime; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
}

