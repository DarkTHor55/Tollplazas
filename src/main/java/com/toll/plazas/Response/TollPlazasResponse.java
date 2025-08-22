package com.toll.plazas.Response;

import com.toll.plazas.DTO.RouteDTO;
import com.toll.plazas.DTO.TollPlazasDTO;
import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TollPlazasResponse {
    RouteDTO route;
    List<TollPlazasDTO> tollPlasas;
}
