package com.toll.plazas.Repository;

import com.toll.plazas.Entity.TollPlazas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TollPlazasRepositry  extends JpaRepository<TollPlazas,Long> {
    Optional<TollPlazas> findByLatitudeAndLongitude(double latitude, double longitude);
}
