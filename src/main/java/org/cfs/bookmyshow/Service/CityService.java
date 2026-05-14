package org.cfs.bookmyshow.Service;

import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.cfs.bookmyshow.DTO.CityRequest;
import org.cfs.bookmyshow.Entity.City;
import org.cfs.bookmyshow.Repository.CityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CityService {

    private final CityRepository cityRepository;

    public City addCity(CityRequest request){
        City city = City.builder()
                .cityName(request.getName())
                .cityState(request.getState())
                .build();

        return cityRepository.save(city);
    }

    public List<City> getAllCity(){
        return cityRepository.findAll();
    }

    public City getCityById(Long id){
        return cityRepository.findById(id).orElseThrow(()-> new RuntimeException("City Not Found " + id));
    }
}
