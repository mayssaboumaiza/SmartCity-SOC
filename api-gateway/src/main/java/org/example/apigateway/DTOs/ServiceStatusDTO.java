package org.example.apigateway.DTOs;


import java.time.Instant;

public class ServiceStatusDTO {
    private Long id;
    private LineDTO line;
    private String status;     // ON_TIME, DELAYED, CANCELLED
    private String message;    // détails
    private Instant updatedAt;

    // Getters / Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LineDTO getLine() { return line; }
    public void setLine(LineDTO line) { this.line = line; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}

