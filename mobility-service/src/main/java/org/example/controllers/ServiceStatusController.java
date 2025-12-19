package org.example.controllers;

import org.example.entities.ServiceStatus;
import org.example.services.ServiceStatusService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/statuses")
public class ServiceStatusController {

    private final ServiceStatusService serviceStatusService;

    public ServiceStatusController(ServiceStatusService serviceStatusService) {
        this.serviceStatusService = serviceStatusService;
    }

    @GetMapping
    public List<ServiceStatus> getAllStatuses() {
        return serviceStatusService.getAllStatuses();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceStatus> getStatusById(@PathVariable Long id) {
        return serviceStatusService.getStatusById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ServiceStatus createStatus(@RequestBody ServiceStatus status) {
        return serviceStatusService.createStatus(status);
    }

    @PutMapping("/{id}")
    public ServiceStatus updateStatus(@PathVariable Long id, @RequestBody ServiceStatus statusDetails) {
        return serviceStatusService.updateStatus(id, statusDetails);
    }

    @DeleteMapping("/{id}")
    public void deleteStatus(@PathVariable Long id) {
        serviceStatusService.deleteStatus(id);
    }
}
