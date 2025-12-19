package org.example.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "schedules")
@Getter
@Setter
public class Schedule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Line line;

    @ManyToOne
    private Stop stop;

    private LocalTime arrivalTime;
    private LocalDate date;

    public Schedule() {}  // Constructeur vide requis par JPA

    public Schedule(Long id, Line line, Stop stop, LocalTime arrivalTime, LocalDate date) {
        this.id = id;
        this.line = line;
        this.stop = stop;
        this.arrivalTime = arrivalTime;
        this.date = date;
    }
}
