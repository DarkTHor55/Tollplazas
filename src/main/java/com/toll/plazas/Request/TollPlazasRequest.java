package com.toll.plazas.Request;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TollPlazasRequest {
    private String destinationPinCode;
    private String sourcePinCode;
}
