package org.example.repositories;

import org.example.entities.Place;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.*;

public interface PlaceRepository extends JpaRepository<Place, Long> {

    Page<Place> findByCategoryContainingIgnoreCaseAndNameContainingIgnoreCase(
            String category,
            String name,
            Pageable pageable
    );
}
