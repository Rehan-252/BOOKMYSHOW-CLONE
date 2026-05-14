package org.cfs.bookmyshow.Repository;

import jakarta.transaction.Transactional;
import org.cfs.bookmyshow.Entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MovieRepository extends JpaRepository<Movie,Long> {

    List<Movie> findByMovieGenre(String genre);
    List<Movie> findByMovieLanguage(String language);
    List<Movie> findByMovieTitleContainingIgnoreCase(String title);

    @Modifying
    @Transactional
    @Query("DELETE FROM Movie m WHERE m.id = :id")
    int deleteMovieById(@Param("id") Long id);
}
