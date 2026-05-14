package org.cfs.bookmyshow.Repository;

import org.cfs.bookmyshow.Entity.Booking;
import org.cfs.bookmyshow.Entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking,Long> {

    List<Booking> findByUser_Id(Long userId);
    List<Booking> findByShow_Id(Long showId);

    @Query("SELECT s.id FROM Booking b JOIN b.seats s WHERE b.show.id = :showId AND b.bookingStatus ='CONFIRMED'")
    List<Long> findBookedSeatIdsByShowId(@Param("showId") Long showId);

}
