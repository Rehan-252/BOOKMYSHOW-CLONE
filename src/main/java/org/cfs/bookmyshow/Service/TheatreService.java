package org.cfs.bookmyshow.Service;

import lombok.RequiredArgsConstructor;
import org.cfs.bookmyshow.DTO.TheatreRequest;
import org.cfs.bookmyshow.Entity.City;
import org.cfs.bookmyshow.Entity.Theater;
import org.cfs.bookmyshow.Repository.TheatreRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TheatreService {

    private final TheatreRepository theatreRepository;
    private final CityService cityService;

    public Theater addTheatre(TheatreRequest request){

        City city = cityService.getCityById(request.getCityId());
        Theater theatre = Theater.builder()
                .theaterName(request.getName())
                .theaterAddress(request.getAddress())
                .city(city)
                .build();

        return theatreRepository.save(theatre);
    }

    public List<Theater> getAllTheatre() {
        return theatreRepository.findAll();
    }

    public Theater getTheatreById(Long id){
        return theatreRepository.findById(id).orElseThrow(()-> new RuntimeException("Theatre Not Found"));
    }

    public List<Theater> getTheatreByCityId(Long cityId){
        return theatreRepository.findByCity_Id(cityId);
    }

}
