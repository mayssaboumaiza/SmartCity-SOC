package org.example.entities;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "public_services")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PublicService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String type;
    private String address;
    private String phone;

    @Column(length = 2000)
    private String description;

    private Double latitude;
    private Double longitude;
}
