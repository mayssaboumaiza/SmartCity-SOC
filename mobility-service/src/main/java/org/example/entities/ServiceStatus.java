package org.example.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.Instant;

@Entity
@Table(name = "service_status")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ServiceStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Line line;

    private String status;      // ON_TIME, DELAYED, CANCELLED
    private String message;     // détails
    private Instant updatedAt;
}
