package com.toll.plazas.DTO;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RouteDTO {
    private String destinationPinCode;
    private String sourcePinCode;
    private double distance;
}
