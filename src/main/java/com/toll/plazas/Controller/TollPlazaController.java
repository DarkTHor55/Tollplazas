package com.toll.plazas.Controller;


import com.toll.plazas.Request.TollPlazasRequest;
import com.toll.plazas.Response.TollPlazasResponse;
import com.toll.plazas.Service.TollPlazasService;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/toll-plazas")
public class TollPlazaController {
//need to handle exception
        @Autowired
        private TollPlazasService tollPlazasService;

        @PostMapping
        public ResponseEntity<?> getTollPlazas(@RequestBody TollPlazasRequest tollPlazasRequest) throws BadRequestException {
            try {
                Object response = tollPlazasService.getAllTollPlazas(tollPlazasRequest);
                return ResponseEntity.ok(response);
            } catch (Exception e) {
                throw new BadRequestException("Something went wrong while fetching toll plazas");
            }
        }


    //    API TO LOAD CSV INTO DATABASE
    @PostMapping("/read-data")
    public String readData(@RequestParam("file") MultipartFile file){
        try {
            tollPlazasService.saveCSVData(file);
            return "Data uploaded successfully!";
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }



}
