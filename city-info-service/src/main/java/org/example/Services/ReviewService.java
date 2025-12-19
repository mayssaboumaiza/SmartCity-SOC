package org.example.Services;


import lombok.RequiredArgsConstructor;
import org.example.entities.Place;
import org.example.entities.Review;
import org.example.repositories.PlaceRepository;
import org.example.repositories.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepo;
    private final PlaceRepository placeRepo;

    public Review create(Long placeId, String authorName, int rating, String comment) {
        Place place = placeRepo.findById(placeId).orElse(null);

        Review r = Review.builder()
                .place(place)
                .authorName(authorName)
                .rating(rating)
                .comment(comment)
                .build();

        return reviewRepo.save(r);
    }

    public List<Review> findByPlace(Long placeId) {
        return reviewRepo.findByPlaceId(placeId);
    }
}

