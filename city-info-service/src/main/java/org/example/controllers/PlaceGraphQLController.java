package org.example.controllers;

import lombok.RequiredArgsConstructor;
import org.example.Services.PlaceService;
import org.example.entities.Place;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller

@RequiredArgsConstructor
public class PlaceGraphQLController {

    private final PlaceService placeService;

    @QueryMapping
    public List<Place> places() {
        return placeService.findAll();
    }

    @QueryMapping
    public Place placeById(@Argument Long id) {
        return placeService.findById(id);
    }

    @MutationMapping
    public Place createPlace(@Argument String name,
                             @Argument String category,
                             @Argument Double latitude,
                             @Argument Double longitude,
                             @Argument String description,
                             @Argument String openingHours) {

        Place p = Place.builder()
                .name(name)
                .category(category)
                .latitude(latitude)
                .longitude(longitude)
                .description(description)
                .openingHours(openingHours)
                .build();

        return placeService.create(p);
    }
}

