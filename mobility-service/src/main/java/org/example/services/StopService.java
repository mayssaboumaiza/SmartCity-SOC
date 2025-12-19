package org.example.services;


import org.springframework.stereotype.Service;
import org.example.entities.Stop;
import org.example.repositories.StopRepository;

import java.util.List;
import java.util.Optional;

@Service
public class StopService {

    private final StopRepository stopRepository;

    public StopService(StopRepository stopRepository) {
        this.stopRepository = stopRepository;
    }

    public List<Stop> getAllStops() {
        return stopRepository.findAll();
    }

    public Optional<Stop> getStopById(Long id) {
        return stopRepository.findById(id);
    }

    public Stop createStop(Stop stop) {
        return stopRepository.save(stop);
    }

    public void initStops() {
        if(getAllStops().isEmpty()) {
            createStop(new Stop(null, "Stop A", 36.8, 10.2));
            createStop(new Stop(null, "Stop B", 36.9, 10.3));
            createStop(new Stop(null, "Stop C", 36.7, 10.1));
        }
    }

    public Stop updateStop(Long id, Stop stopDetails) {
        Stop stop = stopRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Stop not found"));
        stop.setName(stopDetails.getName());
        stop.setLatitude(stopDetails.getLatitude());
        stop.setLongitude(stopDetails.getLongitude());
        return stopRepository.save(stop);
    }

    public void deleteStop(Long id) {
        stopRepository.deleteById(id);
    }
}

