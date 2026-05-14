package org.cfs.bookmyshow.Repository;

import org.cfs.bookmyshow.Entity.Screen;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScreenRepository extends JpaRepository<Screen,Long> {

    List<Screen> findByTheater_Id(Long theatreId);
    
}
