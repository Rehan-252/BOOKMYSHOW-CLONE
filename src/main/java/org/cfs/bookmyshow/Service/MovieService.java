package org.cfs.bookmyshow.Service;


import lombok.RequiredArgsConstructor;
import org.cfs.bookmyshow.DTO.MovieRequest;
import org.cfs.bookmyshow.Entity.Movie;
import org.cfs.bookmyshow.Repository.MovieRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieService {

    private final MovieRepository movieRepository;

    public Movie addMovie(MovieRequest request){
        Movie movie = Movie.builder()
                .movieTitle(request.getTitle())
                .movieDescription(request.getDescription())
                .movieGenre(request.getGenre())
                .movieLanguage(request.getLanguage())
                .movieRating(request.getRating())
                .movieDurationInMinutes(request.getDurationInMinutes())
                .movieReleaseDate(request.getReleaseDate())
                .moviePosterUrl(request.getPosterUrl())
                .build();

        return movieRepository.save(movie);
    }

    public List<Movie> getAllMovie(){
        return movieRepository.findAll();
    }

    public Movie getMovieById(Long id){
        return movieRepository.findById(id).orElseThrow(()-> new RuntimeException("Movie Not Found id: " + id));
    }

    public List<Movie> getMovieByTitle(String title){
        return movieRepository.findByMovieTitleContainingIgnoreCase(title.toLowerCase());
    }

    public List<Movie> getMovieByGenre(String genre){
        return movieRepository.findByMovieGenre(genre);
    }

    public List<Movie> getMovieByLanguage(String language){
        return movieRepository.findByMovieLanguage(language);
    }

    public Movie updateMovie(Long id , Movie movie){
        Movie movie1 = getMovieById(id);
        movie1.setMovieTitle(movie.getMovieTitle());
        movie1.setMovieDescription(movie.getMovieDescription());
        movie1.setMovieLanguage(movie.getMovieLanguage());
        movie1.setMovieGenre(movie.getMovieGenre());
        movie1.setMovieRating(movie.getMovieRating());
        movie1.setMovieDurationInMinutes(movie.getMovieDurationInMinutes());
        movie1.setMovieReleaseDate(movie.getMovieReleaseDate());
        movie1.setMoviePosterUrl(movie.getMoviePosterUrl());

        return movieRepository.save(movie1);
    }

    public Boolean deleteMovie(Long movieId){
        int result = movieRepository.deleteMovieById(movieId);

        if(result>0) return Boolean.TRUE;
        else return Boolean.FALSE;
    }
}
