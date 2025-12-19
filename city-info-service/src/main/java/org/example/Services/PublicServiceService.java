package org.example.Services;


import lombok.RequiredArgsConstructor;
import org.example.entities.PublicService;
import org.example.repositories.PublicServiceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PublicServiceService {

    private final PublicServiceRepository repo;

    public PublicService create(PublicService p) {
        return repo.save(p);
    }

    public List<PublicService> findAll() {
        return repo.findAll();
    }
}

