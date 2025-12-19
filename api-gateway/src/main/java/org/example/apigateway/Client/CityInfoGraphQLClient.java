package org.example.apigateway.Client;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/gateway/cityinfo")
public class CityInfoGraphQLClient {

    private final WebClient webClient;

    public CityInfoGraphQLClient(WebClient cityInfoWebClient) {
        this.webClient = cityInfoWebClient;
    }

    // ===== QUERIES =====
    @GetMapping("/announcements")
    public Mono<Map> getAllAnnouncementsRest() {
        String query = """
            query {
                announcements {
                    id
                    title
                    message
                    category
                    publishedAt
                }
            }
        """;
        return webClient.post()
                .bodyValue(Map.of("query", query))
                .retrieve()
                .bodyToMono(Map.class);
    }

    @GetMapping("/places")
    public Mono<Map> getAllPlacesRest() {
        String query = """
            query {
                places {
                    id
                    name
                    category
                    latitude
                    longitude
                    description
                    openingHours
                }
            }
        """;
        return webClient.post()
                .bodyValue(Map.of("query", query))
                .retrieve()
                .bodyToMono(Map.class);
    }

    @GetMapping("/places/{id}")
    public Mono<Map> getPlaceByIdRest(@PathVariable String id) {
        String query = """
            query($id: ID!) {
                placeById(id: $id) {
                    id
                    name
                    category
                    latitude
                    longitude
                    description
                    openingHours
                }
            }
        """;
        Map<String, Object> variables = Map.of("id", id);
        return webClient.post()
                .bodyValue(Map.of("query", query, "variables", variables))
                .retrieve()
                .bodyToMono(Map.class);
    }

    // ===== MUTATIONS =====
    @PostMapping("/places")
    public Mono<Map> createPlaceRest(@RequestBody Map<String, Object> input) {
        String mutation = """
            mutation($name: String!, $category: String, $latitude: Float, $longitude: Float, $description: String, $openingHours: String) {
                createPlace(name: $name, category: $category, latitude: $latitude, longitude: $longitude, description: $description, openingHours: $openingHours) {
                    id
                    name
                    category
                    latitude
                    longitude
                    description
                    openingHours
                }
            }
        """;
        Map<String, Object> variables = Map.of(
                "name", input.get("name"),
                "category", input.get("category"),
                "latitude", input.get("latitude"),
                "longitude", input.get("longitude"),
                "description", input.get("description"),
                "openingHours", input.get("openingHours")
        );
        return webClient.post()
                .bodyValue(Map.of("query", mutation, "variables", variables))
                .retrieve()
                .bodyToMono(Map.class);
    }
}
