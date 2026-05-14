package org.cfs.bookmyshow.Service;

import lombok.RequiredArgsConstructor;
import org.cfs.bookmyshow.DTO.ShowRequest;
import org.cfs.bookmyshow.Entity.Movie;
import org.cfs.bookmyshow.Entity.Screen;
import org.cfs.bookmyshow.Entity.Show;
import org.cfs.bookmyshow.Repository.ScreenRepository;
import org.cfs.bookmyshow.Repository.ShowRepository;
import org.springframework.stereotype.Service;

import javax.crypto.ShortBufferException;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ShowService {

    private final ShowRepository showRepository;
    private final MovieService movieService;
    private final ScreenService screenService;


    public Show addShow(ShowRequest request){

        Movie movie = movieService.getMovieById(request.getScreen().getId());
        Screen screen = screenService.getScreenById(request.getScreen().getId());

        Show show = Show.builder()
                .movie(movie)
                .screen(screen)
                .showDate(request.getShowDate())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .ticketPrice(request.getTicketPrice())
                .build();

        return showRepository.save(show);
    }


    public List<Show> getAllShow(){
        return showRepository.findAll();
    }

    public Show getShowById(Long id){
        return showRepository.findById(id).orElseThrow(()-> new RuntimeException("Show Not Found id: " + id));
    }

    public List<Show> getShowByMovieId(Long movieId){
        return showRepository.findByMovie_Id(movieId);
    }

    public List<Show> getShowByScreenId(Long screenId){
        return showRepository.findByScreen_Id(screenId);
    }

    public List<Show> getShowByMovieIdAndShowDate(Long movieId, LocalDate date){
        return showRepository.findByMovie_IdAndShowDate(movieId,date);
    }

    public List<Show> getShowByScreenIdAndShowDate(Long ScreenId, LocalDate date){
        return showRepository.findByScreen_IdAndShowDate(ScreenId,date);
    }

}
