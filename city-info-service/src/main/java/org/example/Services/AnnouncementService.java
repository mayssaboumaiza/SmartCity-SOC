package org.example.Services;


import lombok.RequiredArgsConstructor;
import org.example.entities.Announcement;
import org.example.repositories.AnnouncementRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AnnouncementService {

    private final AnnouncementRepository repo;

    public Announcement create(Announcement a) {
        a.setPublishedAt(Instant.now());
        return repo.save(a);
    }

    public List<Announcement> findAll() {
        return repo.findAll();
    }
}

