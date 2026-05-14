package org.cfs.bookmyshow.Controller;

import lombok.RequiredArgsConstructor;
import org.cfs.bookmyshow.DTO.MovieRequest;
import org.cfs.bookmyshow.Entity.Movie;
import org.cfs.bookmyshow.Service.MovieService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @PostMapping
    public ResponseEntity<Movie> addMovie(@RequestBody MovieRequest request){
        return ResponseEntity.ok(movieService.addMovie(request));
    }

    @GetMapping
    public ResponseEntity<List<Movie>> getAllMovie(){
        return ResponseEntity.ok(movieService.getAllMovie());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Movie> getMovieById(@PathVariable Long id){
        return ResponseEntity.ok(movieService.getMovieById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Movie>> getMovieByTitle(@RequestParam String title){
        return ResponseEntity.ok(movieService.getMovieByTitle(title));
    }

    @GetMapping("/genre/{genre}")
    public ResponseEntity<List<Movie>> getMovieByGenre(@PathVariable String genre){
        return ResponseEntity.ok(movieService.getMovieByGenre(genre));
    }

    @GetMapping("/language/{language}")
    public ResponseEntity<List<Movie>> getMovieByLanguage(@PathVariable String language){
        return ResponseEntity.ok(movieService.getMovieByLanguage(language));
    }

    @PutMapping("/{movieId}")
    public ResponseEntity<Movie> updateMovie(@PathVariable Long movieId, @RequestBody Movie movie){
        return ResponseEntity.ok(movieService.updateMovie(movieId,movie));
    }

    @DeleteMapping("/{movieId}")
    public ResponseEntity<Boolean> deleteMovie(@PathVariable Long movieId){
        return ResponseEntity.ok(movieService.deleteMovie(movieId));
    }
}
