package com.toll.plazas.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.toll.plazas.Response.RouteResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;

@Service
public class OsrmService {

    private final WebClient webClient;
    private final ObjectMapper objectMapper;

    public OsrmService(WebClient.Builder builder, ObjectMapper objectMapper) {
        this.webClient = builder.baseUrl("http://router.project-osrm.org").build();
        this.objectMapper = objectMapper;
    }

    public RouteResponse getRoute(double lat1, double lon1, double lat2, double lon2) {
        String response = webClient.get()
                .uri("/route/v1/driving/" + lon1 + "," + lat1 + ";" + lon2 + "," + lat2
                        + "?overview=full&geometries=geojson")
                .retrieve()
                .bodyToMono(String.class)
                .block();

        try {
            JsonNode root = objectMapper.readTree(response);
            double distanceMeters = root.get("routes").get(0).get("distance").asDouble();
            double distanceKm = distanceMeters / 1000.0;

            List<List<Double>> coords = new ArrayList<>();
            for (JsonNode point : root.get("routes").get(0).get("geometry").get("coordinates")) {
                List<Double> latlon = new ArrayList<>();
                latlon.add(point.get(1).asDouble()); // lat
                latlon.add(point.get(0).asDouble()); // lon
                coords.add(latlon);
            }

            return new RouteResponse(distanceKm, coords);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
