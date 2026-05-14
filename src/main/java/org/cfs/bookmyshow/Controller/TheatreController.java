package org.cfs.bookmyshow.Controller;


import lombok.RequiredArgsConstructor;
import org.cfs.bookmyshow.DTO.TheatreRequest;
import org.cfs.bookmyshow.Entity.Theater;
import org.cfs.bookmyshow.Service.TheatreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theaters")
@RequiredArgsConstructor
public class TheatreController {

    private final TheatreService theatreService;

    @PostMapping
    public ResponseEntity<Theater> addTheatre(@RequestBody TheatreRequest request){
        return ResponseEntity.ok(theatreService.addTheatre(request));
    }

    @GetMapping
    public ResponseEntity<List<Theater>> getAllTheatre(){
        return ResponseEntity.ok(theatreService.getAllTheatre());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Theater> getTheatreById(@PathVariable Long id){
        return ResponseEntity.ok(theatreService.getTheatreById(id));
    }

    @GetMapping("/city/{cityId}")
    public ResponseEntity<List<Theater>> getTheatreByCityId(@PathVariable Long cityId){
        return ResponseEntity.ok(theatreService.getTheatreByCityId(cityId));
    }
}
