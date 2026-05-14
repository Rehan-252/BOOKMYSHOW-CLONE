package org.cfs.bookmyshow.Service;

import lombok.RequiredArgsConstructor;
import org.cfs.bookmyshow.DTO.ScreenRequest;
import org.cfs.bookmyshow.Entity.Screen;
import org.cfs.bookmyshow.Entity.Theater;
import org.cfs.bookmyshow.Repository.ScreenRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ScreenService {

    private final ScreenRepository screenRepository;
    private final TheatreService theatreService;

    public Screen addScreen(ScreenRequest request){
        Theater theatre = theatreService.getTheatreById(request.getTheatreId());
        Screen screen = Screen.builder()
                .screenName(request.getName())
                .ScreenTotalSeats(request.getTotalSeats())
                .theater(theatre)
                .build();

        return screenRepository.save(screen);
    }

    public List<Screen> getAllScreen(){
        return screenRepository.findAll();
    }

    public Screen getScreenById(Long id){
        return screenRepository.findById(id).orElseThrow(()-> new RuntimeException("Screen Not Found"));
    }

    public List<Screen> getScreenByTheatreId(Long theatreId){
        return screenRepository.findByTheater_Id(theatreId);
    }

}

