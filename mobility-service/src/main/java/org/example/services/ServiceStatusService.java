package org.example.services;

import org.example.entities.Line;
import org.springframework.stereotype.Service;
import org.example.entities.ServiceStatus;
import org.example.repositories.ServiceStatusRepository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class ServiceStatusService {

    private final ServiceStatusRepository serviceStatusRepository;

    public ServiceStatusService(ServiceStatusRepository serviceStatusRepository) {
        this.serviceStatusRepository = serviceStatusRepository;
    }

    public List<ServiceStatus> getAllStatuses() {
        return serviceStatusRepository.findAll();
    }

    public Optional<ServiceStatus> getStatusById(Long id) {
        return serviceStatusRepository.findById(id);
    }

    public ServiceStatus createStatus(ServiceStatus status) {
        return serviceStatusRepository.save(status);
    }

    public void initServiceStatuses(LineService lineService) {
        if(getAllStatuses().isEmpty()) {
            List<Line> lines = lineService.getAllLines();
            for(Line line : lines) {
                createStatus(new ServiceStatus(null, line, "ON_TIME", "Everything is fine", Instant.now()));
            }
        }
    }

    public ServiceStatus updateStatus(Long id, ServiceStatus statusDetails) {
        ServiceStatus status = serviceStatusRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ServiceStatus not found"));
        status.setLine(statusDetails.getLine());
        status.setStatus(statusDetails.getStatus());
        status.setMessage(statusDetails.getMessage());
        status.setUpdatedAt(statusDetails.getUpdatedAt());
        return serviceStatusRepository.save(status);
    }

    public void deleteStatus(Long id) {
        serviceStatusRepository.deleteById(id);
    }
}

