package com.toll.plazas.DTO;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TollPlazasDTO {
    private String name;
    private String longitude;
    private String latitude;
    private String distanceFromSource;
}
