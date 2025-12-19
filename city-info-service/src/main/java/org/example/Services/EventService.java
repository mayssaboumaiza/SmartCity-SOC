package org.example.Services;


import lombok.RequiredArgsConstructor;
import org.example.entities.Event;
import org.example.entities.Place;
import org.example.repositories.EventRepository;
import org.example.repositories.PlaceRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepo;
    private final PlaceRepository placeRepo;

    public Event create(Event e, Long placeId) {
        Place place = placeRepo.findById(placeId).orElse(null);
        e.setPlace(place);
        return eventRepo.save(e);
    }

    public List<Event> findAll() {
        return eventRepo.findAll();
    }
}

