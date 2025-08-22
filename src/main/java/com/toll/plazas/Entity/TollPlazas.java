package com.toll.plazas.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "toll_plaza")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TollPlazas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(name = "geo_state", length = 100)
    private String geoState;

    @Column(nullable = false)
    private double latitude;

    @Column(nullable = false)
    private double longitude;
}
