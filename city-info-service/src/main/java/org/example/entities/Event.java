package org.example.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "events")
@Data
@NoArgsConstructor

@Builder
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "place_id")
    private Place place;

    private Instant startTime;
    private Instant endTime;

    @Column(length = 2000)
    private String description;
    public Event(Long id, String title, Place place, Instant startTime, Instant endTime, String description) {
        this.id = id;
        this.title = title;
        this.place = place;
        this.startTime = startTime;
        this.endTime = endTime;
        this.description = description;
    }

}
