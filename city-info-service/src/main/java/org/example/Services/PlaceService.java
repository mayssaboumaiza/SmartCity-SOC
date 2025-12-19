package org.example.Services;

import lombok.RequiredArgsConstructor;
import org.example.entities.Place;
import org.example.repositories.PlaceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlaceService {

    private final PlaceRepository placeRepository;

    public Place create(Place p) {
        return placeRepository.save(p);
    }

    public List<Place> findAll() {
        return placeRepository.findAll();
    }

    public Place findById(Long id) {
        return placeRepository.findById(id).orElse(null);
    }
}
