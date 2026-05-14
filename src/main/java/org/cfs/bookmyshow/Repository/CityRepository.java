package org.cfs.bookmyshow.Repository;

import org.cfs.bookmyshow.Entity.City;
import org.cfs.bookmyshow.Entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CityRepository extends JpaRepository<City,Long> {

}
