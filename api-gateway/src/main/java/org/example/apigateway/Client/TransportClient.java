package org.example.apigateway.Client;

import org.example.apigateway.DTOs.LineDTO;
import org.example.apigateway.DTOs.StopDTO;
import org.example.apigateway.DTOs.ScheduleDTO;
import org.example.apigateway.DTOs.ServiceStatusDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/gateway/transport")
public class TransportClient {

    private final WebClient webClient;

    public TransportClient(WebClient.Builder builder) {
        // Base URL de mobility-service dans le réseau Docker
        this.webClient = builder.baseUrl("http://localhost:8082").build();
    }

    @GetMapping("/lines")
    public Flux<LineDTO> getAllLines() {
        return webClient.get()
                .uri("/api/lines")
                .retrieve()
                .bodyToFlux(LineDTO.class);
    }

    public Mono<LineDTO> getLineById(Long id) {
        return webClient.get()
                .uri("/api/lines/{id}", id)
                .retrieve()
                .bodyToMono(LineDTO.class);
    }

    // ===== STOPS =====
    public Flux<StopDTO> getAllStops() {
        return webClient.get()
                .uri("/api/stops")
                .retrieve()
                .bodyToFlux(StopDTO.class);
    }

    public Mono<StopDTO> getStopById(Long id) {
        return webClient.get()
                .uri("/api/stops/{id}", id)
                .retrieve()
                .bodyToMono(StopDTO.class);
    }

    // ===== SCHEDULES =====
    public Flux<ScheduleDTO> getAllSchedules() {
        return webClient.get()
                .uri("/api/schedules")
                .retrieve()
                .bodyToFlux(ScheduleDTO.class);
    }

    public Mono<ScheduleDTO> getScheduleById(Long id) {
        return webClient.get()
                .uri("/api/schedules/{id}", id)
                .retrieve()
                .bodyToMono(ScheduleDTO.class);
    }

    // ===== SERVICE STATUSES =====
    public Flux<ServiceStatusDTO> getAllStatuses() {
        return webClient.get()
                .uri("/api/statuses")
                .retrieve()
                .bodyToFlux(ServiceStatusDTO.class);
    }

    public Mono<ServiceStatusDTO> getStatusById(Long id) {
        return webClient.get()
                .uri("/api/statuses/{id}", id)
                .retrieve()
                .bodyToMono(ServiceStatusDTO.class);
    }
}
