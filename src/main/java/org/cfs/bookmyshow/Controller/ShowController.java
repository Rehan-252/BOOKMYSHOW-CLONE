package org.cfs.bookmyshow.Controller;

import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.cfs.bookmyshow.DTO.ShowRequest;
import org.cfs.bookmyshow.Entity.Show;
import org.cfs.bookmyshow.Service.ShowService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/shows")
@RequiredArgsConstructor
public class ShowController {

    private final ShowService showService;

    @PostMapping
    public ResponseEntity<Show> addShow(@RequestBody ShowRequest request){
        return ResponseEntity.ok(showService.addShow(request));
    }

    @GetMapping
    public ResponseEntity<List<Show>> getAllShow(){
        return ResponseEntity.ok(showService.getAllShow());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Show> getShowById(@PathVariable Long id){
        return ResponseEntity.ok(showService.getShowById(id));
    }

    @GetMapping("/movie/{movieId}")
    public ResponseEntity<List<Show>> getShowByMovieId(@PathVariable Long movieId){
        return ResponseEntity.ok(showService.getShowByMovieId(movieId));
    }

    @GetMapping("/screen/{screenId}")
    public ResponseEntity<List<Show>> getShowByScreenId(@PathVariable Long screenId){
        return ResponseEntity.ok(showService.getShowByScreenId(screenId));
    }

    @GetMapping("/movie/{id}/date")
    public ResponseEntity<List<Show>> getShowByMovieIdAndShowDate(@PathVariable Long movieId,
                                                                  @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date){
        return ResponseEntity.ok(showService.getShowByMovieIdAndShowDate(movieId,date));
    }
}
