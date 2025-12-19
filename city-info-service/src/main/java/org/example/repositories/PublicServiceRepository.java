package org.example.repositories;


import org.example.entities.PublicService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PublicServiceRepository extends JpaRepository<PublicService, Long> {
}

