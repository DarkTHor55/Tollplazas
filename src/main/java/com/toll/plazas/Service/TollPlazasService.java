package com.toll.plazas.Service;


import com.opencsv.CSVReader;
import com.toll.plazas.DTO.RouteDTO;
import com.toll.plazas.DTO.TollPlazasDTO;
import com.toll.plazas.Entity.TollPlazas;
import com.toll.plazas.Repository.TollPlazasRepositry;
import com.toll.plazas.Request.TollPlazasRequest;
import com.toll.plazas.Response.LocationResponse;
import com.toll.plazas.Response.RouteResponse;
import com.toll.plazas.Response.TollPlazasResponse;
import org.apache.coyote.BadRequestException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TollPlazasService {
    @Autowired
    private NominatimService nominatimService;
    @Autowired
    private OsrmService osrmService;
    @Autowired
    private TollPlazasRepositry tollPlazasRepositry;

    public TollPlazasResponse getAllTollPlazas(TollPlazasRequest tollPlazasRequest) throws BadRequestException {
        LocationResponse sourceLocationResponse = nominatimService.getLatLongByPincode(tollPlazasRequest.getSourcePinCode());
        LocationResponse destinationLocationResponse = nominatimService.getLatLongByPincode(tollPlazasRequest.getDestinationPinCode());

        RouteResponse distance = osrmService.getRoute(Double.parseDouble(sourceLocationResponse.getLat()), Double.parseDouble(sourceLocationResponse.getLon()), Double.parseDouble(destinationLocationResponse.getLat()), Double.parseDouble(destinationLocationResponse.getLon()));
        if (sourceLocationResponse == null || destinationLocationResponse == null) {
            throw new BadRequestException("Enter Valid Pincode ");
        }
        System.out.println(distance.getDistanceKm());
        RouteDTO route = RouteDTO.builder()
                .destinationPinCode(tollPlazasRequest.getDestinationPinCode())
                .sourcePinCode(tollPlazasRequest.getSourcePinCode())
                .distance(distance.getDistanceKm())
                .build();

        List<TollPlazasDTO> listOfTollPlazas = new ArrayList<>();

        System.out.println(distance.getCoordinates().size());
        for (List<Double> coord : distance.getCoordinates()) {
            double lat = coord.get(0);
            double lon = coord.get(1);

            Optional<TollPlazas> curr = tollPlazasRepositry.findByLatitudeAndLongitude(lat,lon);
            System.out.println(curr.get());

            if (curr.isPresent()) {
                    TollPlazas currentTollPlaza = curr.get();
                System.out.println(currentTollPlaza.getLatitude());
                System.out.println(currentTollPlaza);


//               distance from source to current tollplazas

                RouteResponse currentPlazaDistance = osrmService.getRoute(Double.parseDouble(sourceLocationResponse.getLat()), Double.parseDouble(sourceLocationResponse.getLon()), Double.parseDouble(String.valueOf(currentTollPlaza.getLatitude())), Double.parseDouble(String.valueOf(currentTollPlaza.getLongitude())));
                TollPlazasDTO curTollPlazaInway = TollPlazasDTO.builder()
                        .name(currentTollPlaza.getName())
                        .distanceFromSource(String.valueOf(currentPlazaDistance.getDistanceKm()))
                        .latitude(String.valueOf(currentTollPlaza.getLatitude()))
                        .longitude(String.valueOf(currentTollPlaza.getLongitude()))
                        .build();


                listOfTollPlazas.add(curTollPlazaInway);
            }
        }

        TollPlazasResponse result = new TollPlazasResponse();
        result.setRoute(route);
        result.setTollPlasas(listOfTollPlazas);

        return result;

    }

    public void saveCSVData(MultipartFile file) throws Exception {
        try (CSVReader reader = new CSVReader(new InputStreamReader(file.getInputStream()))) {

            String[] line;
            reader.readNext(); // header skip
            while ((line = reader.readNext()) != null) {
                TollPlazas plaza = TollPlazas.builder()
                        .name(line[2])
                        .geoState(line[3])
                        .latitude(Double.parseDouble(line[1]))
                        .longitude(Double.parseDouble(line[0]))
                        .build();
                tollPlazasRepositry.save(plaza);
            }
        }
    }
}
