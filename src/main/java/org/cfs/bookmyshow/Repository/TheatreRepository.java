package org.cfs.bookmyshow.Repository;

import org.cfs.bookmyshow.Entity.Theater;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TheatreRepository extends JpaRepository<Theater,Long> {

    List<Theater> findByCity_Id(Long cityId);
}
