package com.toll.plazas.Response;

import java.util.List;
import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RouteResponse {
    private double distanceKm;
    private List<List<Double>> coordinates;
}
