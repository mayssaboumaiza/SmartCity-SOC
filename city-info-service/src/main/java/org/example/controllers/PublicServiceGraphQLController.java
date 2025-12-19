package org.example.controllers;


import lombok.RequiredArgsConstructor;
import org.example.entities.PublicService;
import org.example.Services.PublicServiceService;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller

@RequiredArgsConstructor
public class PublicServiceGraphQLController {

    private final PublicServiceService service;

    @QueryMapping
    public List<PublicService> publicServices() {
        return service.findAll();
    }

    @MutationMapping
    public PublicService createPublicService(
            @Argument String name,
            @Argument String type,
            @Argument String address,
            @Argument String phone,
            @Argument String description,
            @Argument Double latitude,
            @Argument Double longitude
    ) {
        PublicService p = PublicService.builder()
                .name(name)
                .type(type)
                .address(address)
                .phone(phone)
                .description(description)
                .latitude(latitude)
                .longitude(longitude)
                .build();

        return service.create(p);
    }
}
