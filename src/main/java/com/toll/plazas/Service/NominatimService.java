package com.toll.plazas.Service;
import com.toll.plazas.Response.LocationResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class NominatimService {

    private final WebClient webClient;
    private final ObjectMapper objectMapper;

    public NominatimService(WebClient.Builder webClientBuilder, ObjectMapper objectMapper) {
        this.webClient = webClientBuilder
                .baseUrl("https://nominatim.openstreetmap.org")
                .build();
        this.objectMapper = objectMapper;
    }

    public LocationResponse getLatLongByPincode(String pincode) {
        String response = this.webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/search")
                        .queryParam("q", pincode)
                        .queryParam("countrycodes", "in")
                        .queryParam("format", "json")
                        .build())
                .retrieve()
                .bodyToMono(String.class)
                .block();

        try {
            JsonNode root = objectMapper.readTree(response);
            if (root.isArray() && root.size() > 0) {
                String lat = root.get(0).get("lat").asText();
                String lon = root.get(0).get("lon").asText();
                return new LocationResponse(lat, lon);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}

