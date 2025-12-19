package org.example;


import org.example.entities.*;
import org.example.repositories.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class DataInitializer implements CommandLineRunner {

    private final PlaceRepository placeRepository;
    private final EventRepository eventRepository;
    private final PublicServiceRepository publicServiceRepository;
    private final ReviewRepository reviewRepository;
    private final AnnouncementRepository announcementRepository;

    public DataInitializer(PlaceRepository placeRepository,
                           EventRepository eventRepository,
                           PublicServiceRepository publicServiceRepository,
                           ReviewRepository reviewRepository,
                           AnnouncementRepository announcementRepository) {
        this.placeRepository = placeRepository;
        this.eventRepository = eventRepository;
        this.publicServiceRepository = publicServiceRepository;
        this.reviewRepository = reviewRepository;
        this.announcementRepository = announcementRepository;
    }

    @Override
    public void run(String... args) {
        // =======================
        // PLACES
        // =======================
        placeRepository.save(new Place(1L, "Central Park", "Parc", 36.8065, 10.1815, "Grand parc urbain au centre de la ville", "08:00-20:00"));
        placeRepository.save(new Place(2L, "Musée National", "Musée", 36.8070, 10.1760, "Musée d'art et d'histoire", "09:00-18:00"));
        placeRepository.save(new Place(3L, "Café Le Soleil", "Café", 36.8050, 10.1780, "Café populaire avec terrasse", "07:00-23:00"));
        placeRepository.save(new Place(4L, "Théâtre Municipal", "Théâtre", 36.8030, 10.1730, "Salle de spectacles et concerts", "10:00-22:00"));

        // =======================
        // EVENTS
        // =======================
        eventRepository.save(new Event(
                1L,
                "Concert Jazz",
                placeRepository.getReferenceById(4L),   // Place ici
                Instant.parse("2025-06-12T18:00:00Z"),
                Instant.parse("2025-06-12T20:00:00Z"),
                "Concert de jazz en plein air"          // Description ici
        ));

        eventRepository.save(new Event(
                2L,
                "Expo Peinture Moderne",
                placeRepository.getReferenceById(2L),
                Instant.parse("2025-07-01T09:00:00Z"),
                Instant.parse("2025-07-30T18:00:00Z"),
                "Exposition des artistes contemporains"
        ));

        eventRepository.save(new Event(
                3L,
                "Soirée Poésie",
                placeRepository.getReferenceById(3L),
                Instant.parse("2025-06-20T19:30:00Z"),
                Instant.parse("2025-06-20T21:00:00Z"),
                "Lecture de poèmes"
        ));


        // =======================
        // PUBLIC SERVICES
        // =======================
        publicServiceRepository.save(new PublicService(1L, "Mairie Centrale", "Mairie", "Rue de la République", "71234567", "Service administratif principal", 36.8061, 10.1711));
        publicServiceRepository.save(new PublicService(2L, "Hôpital Régional", "Hôpital", "Avenue de la Santé", "71333444", "Centre hospitalier régional", 36.8100, 10.1850));
        publicServiceRepository.save(new PublicService(3L, "Commissariat Principal", "Police", "Boulevard Sécurité", "71444555", "Sécurité publique et assistance", 36.8080, 10.1790));

        // =======================
        // REVIEWS
        // =======================
        reviewRepository.save(new Review(1L, "Karim", 5, "Très beau parc, idéal pour se détendre", placeRepository.getReferenceById(1L)));
        reviewRepository.save(new Review(2L, "Amira", 4, "Le musée est magnifique mais parfois bondé", placeRepository.getReferenceById(2L)));
        reviewRepository.save(new Review(3L, "Sami", 3, "Bon café mais service un peu lent", placeRepository.getReferenceById(3L)));
        reviewRepository.save(new Review(4L, "Nadia", 5, "Spectacle exceptionnel !", placeRepository.getReferenceById(4L)));

        // =======================
        // ANNOUNCEMENTS
        // =======================
        announcementRepository.save(new Announcement(1L, "Travaux Avenue Habib Bourguiba", "La circulation sera perturbée pendant 3 jours.", "Travaux", Instant.now()));
        announcementRepository.save(new Announcement(2L, "Alerte Météo", "Vents forts prévus ce soir.", "Météo", Instant.now()));
        announcementRepository.save(new Announcement(3L, "Évènement Culturel", "Festival de la musique du 20 au 25 juin.", "Culture", Instant.now()));
    }
}
