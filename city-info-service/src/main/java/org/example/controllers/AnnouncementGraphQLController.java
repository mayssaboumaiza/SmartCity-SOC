package org.example.controllers;


import lombok.RequiredArgsConstructor;
import org.example.entities.Announcement;
import org.example.Services.AnnouncementService;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller

@RequiredArgsConstructor
public class AnnouncementGraphQLController {

    private final AnnouncementService service;

    @QueryMapping
    public List<Announcement> announcements() {
        return service.findAll();
    }

    @MutationMapping
    public Announcement createAnnouncement(
            @Argument String title,
            @Argument String message,
            @Argument String category
    ) {
        Announcement a = Announcement.builder()
                .title(title)
                .message(message)
                .category(category)
                .build();

        return service.create(a);
    }
}

