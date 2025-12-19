package org.example.controllers;

import org.example.entities.Stop;
import org.example.services.StopService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stops")
public class StopController {

    private final StopService stopService;

    public StopController(StopService stopService) {
        this.stopService = stopService;
    }

    @GetMapping
    public List<Stop> getAllStops() {
        return stopService.getAllStops();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Stop> getStopById(@PathVariable Long id) {
        return stopService.getStopById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Stop createStop(@RequestBody Stop stop) {
        return stopService.createStop(stop);
    }

    @PutMapping("/{id}")
    public Stop updateStop(@PathVariable Long id, @RequestBody Stop stopDetails) {
        return stopService.updateStop(id, stopDetails);
    }

    @DeleteMapping("/{id}")
    public void deleteStop(@PathVariable Long id) {
        stopService.deleteStop(id);
    }
}
