package org.example.controllers;


import lombok.RequiredArgsConstructor;
import org.example.entities.Review;
import org.example.Services.ReviewService;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller

@RequiredArgsConstructor
public class ReviewGraphQLController {

    private final ReviewService reviewService;

    @QueryMapping
    public List<Review> reviewsByPlace(@Argument Long placeId) {
        return reviewService.findByPlace(placeId);
    }

    @MutationMapping
    public Review addReview(
            @Argument Long placeId,
            @Argument String authorName,
            @Argument int rating,
            @Argument String comment
    ) {
        return reviewService.create(placeId, authorName, rating, comment);
    }
}

