package com.toll.plazas.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Builder@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class pincode {
    @Id
    private String pincode;
    private double latitude;
    private double longitude ;
}
