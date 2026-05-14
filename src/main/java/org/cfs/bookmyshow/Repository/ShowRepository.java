package org.cfs.bookmyshow.Repository;

import jdk.dynalink.linker.LinkerServices;
import org.cfs.bookmyshow.Entity.Show;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ShowRepository extends JpaRepository<Show,Long> {

    List<Show> findByMovie_Id(Long movieId);
    List<Show> findByScreen_Id(Long screenId);
    List<Show> findByMovie_IdAndShowDate(Long movieId, LocalDate showDate);
    List<Show> findByScreen_IdAndShowDate(Long screenId, LocalDate showDate);

}
