package org.cfs.bookmyshow.Controller;


import lombok.RequiredArgsConstructor;
import org.cfs.bookmyshow.DTO.CityRequest;
import org.cfs.bookmyshow.Entity.City;
import org.cfs.bookmyshow.Service.CityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cities")
@RequiredArgsConstructor
public class CityController {

    private final CityService cityService;

    @PostMapping
    public ResponseEntity<City> addCity(@RequestBody CityRequest request){
        return ResponseEntity.ok(cityService.addCity(request));
    }

    @GetMapping
    public ResponseEntity<List<City>> getAllCity(){
        return ResponseEntity.ok(cityService.getAllCity());
    }

    @GetMapping("/{id}")
    public ResponseEntity<City> getCityById(@PathVariable Long id){
        return ResponseEntity.ok(cityService.getCityById(id));
    }

 }
