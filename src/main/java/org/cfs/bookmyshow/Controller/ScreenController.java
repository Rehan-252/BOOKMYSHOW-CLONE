package org.cfs.bookmyshow.Controller;


import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.cfs.bookmyshow.DTO.ScreenRequest;
import org.cfs.bookmyshow.Entity.Screen;
import org.cfs.bookmyshow.Service.ScreenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/screens")
@RequiredArgsConstructor
public class ScreenController {

    private final ScreenService screenService;

    @PostMapping
    public ResponseEntity<Screen> addScreen(@RequestBody ScreenRequest request){
        return ResponseEntity.ok(screenService.addScreen(request));
    }

    @GetMapping
    public ResponseEntity<List<Screen>> getAllScreen(){
        return ResponseEntity.ok(screenService.getAllScreen());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Screen> getScreenById(@PathVariable Long id){
        return ResponseEntity.ok(screenService.getScreenById(id));
    }

    @GetMapping("/screen/{theatreId}")
    public ResponseEntity<List<Screen>> getScreenByTheatreId(@PathVariable Long theatreId){
        return ResponseEntity.ok(screenService.getScreenByTheatreId(theatreId));
    }

}
