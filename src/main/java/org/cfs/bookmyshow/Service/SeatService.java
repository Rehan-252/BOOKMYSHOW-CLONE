package org.cfs.bookmyshow.Service;

import lombok.RequiredArgsConstructor;
import org.cfs.bookmyshow.DTO.SeatRequest;
import org.cfs.bookmyshow.Entity.Screen;
import org.cfs.bookmyshow.Entity.Seat;
import org.cfs.bookmyshow.Repository.SeatRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SeatService {

    private final SeatRepository seatRepository;
    private final ScreenService screenService;


    public Seat addSeat(SeatRequest request){
        Screen screen = screenService.getScreenById(request.getScreenId());

        Seat seat = Seat.builder()
                .seatType(request.getSeatType())
                .seatsRow(request.getSeatRow())
                .seatsColumn(request.getSeatCol())
                .screen(screen)
                .build();
        return seatRepository.save(seat);
    }

    public List<Seat> getAllSeat(){
        return seatRepository.findAll();
    }

    public Seat getSeatById(Long id){
        return seatRepository.findById(id).orElseThrow(()-> new RuntimeException("Seat Not Found"));
    }

    public List<Seat> getSeatByScreenId(Long screenId){
        return seatRepository.findByScreen_Id(screenId);
    }

}
