package com.toll.plazas.Response;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class LocationResponse {
    private String lat;
    private String lon;
}
