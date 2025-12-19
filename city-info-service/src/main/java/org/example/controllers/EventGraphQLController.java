package org.example.controllers;


import lombok.RequiredArgsConstructor;
import org.example.entities.Event;
import org.example.Services.EventService;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;

import java.time.Instant;
import java.util.List;

@Controller

@RequiredArgsConstructor
public class EventGraphQLController {

    private final EventService eventService;

    @QueryMapping
    public List<Event> events() {
        return eventService.findAll();
    }

    @MutationMapping
    public Event createEvent(
            @Argument String title,
            @Argument String description,
            @Argument String startTime,
            @Argument String endTime,
            @Argument Long placeId
    ) {
        Event e = Event.builder()
                .title(title)
                .description(description)
                .startTime(startTime != null ? Instant.parse(startTime) : null)
                .endTime(endTime != null ? Instant.parse(endTime) : null)
                .build();

        return eventService.create(e, placeId);
    }
}

