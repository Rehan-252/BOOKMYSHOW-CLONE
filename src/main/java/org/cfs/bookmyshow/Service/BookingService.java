package org.cfs.bookmyshow.Service;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.cfs.bookmyshow.DTO.BookingRequest;
import org.cfs.bookmyshow.Entity.Booking;
import org.cfs.bookmyshow.Entity.Seat;
import org.cfs.bookmyshow.Entity.Show;
import org.cfs.bookmyshow.Entity.User;
import org.cfs.bookmyshow.Enums.BookingStatus;
import org.cfs.bookmyshow.Repository.BookingRepository;
import org.cfs.bookmyshow.Repository.SeatRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserService userService;
    private final ShowService showService;
    private final SeatRepository seatRepository;

    public Booking createBooking(BookingRequest request){
        User user = userService.getUserById(request.getUserId());
        Show show = showService.getShowById(request.getShowId());

        List<Long> alreadyBookedSeats = bookingRepository.findBookedSeatIdsByShowId(show.getId());

        for(Long seatId : request.getSeatIds()){
            if(alreadyBookedSeats.contains(seatId)){
                throw new RuntimeException("Seat with id : " + seatId + " already Booked.");
            }
        }

        List<Seat> seats = seatRepository.findAllById(request.getSeatIds());
        if(seats.size() != request.getSeatIds().size()){
            throw new RuntimeException("Some seats are invalid");
        }

        double price = seats.size()*show.getTicketPrice();
        Booking booking = Booking.builder()
                .user(user)
                .show(show)
                .seats(seats)
                .bookingTotalPrice(price)
                .bookingStatus(BookingStatus.CONFIRMED)
                .build();

        return bookingRepository.save(booking);
    }

    public Booking getBookingById(Long bookingId){
        return bookingRepository.findById(bookingId)
                .orElseThrow(()-> new RuntimeException("Booking Not Found" + bookingId));
    }

    public List<Booking> getBookingByUserId(Long userId){
        return bookingRepository.findByUser_Id(userId);
    }

    @Transactional
    public Booking cancelBooking(Long id){
        Booking booking = getBookingById(id);
        booking.setBookingStatus(BookingStatus.CANCELLED);
        return bookingRepository.save(booking);
    }

    public List<Seat> getAvailableSeats(Long showId){
        Show show = showService.getShowById(showId);
        List<Seat> allSeats = seatRepository.findByScreen_Id(show.getScreen().getId());
        List<Long> availableSeats = bookingRepository.findBookedSeatIdsByShowId(showId);

        return allSeats.stream()
                .filter(seat -> !availableSeats.contains(seat.getId()))
                .toList();
    }

}
