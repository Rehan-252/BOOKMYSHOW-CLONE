package org.cfs.bookmyshow.Controller;


import lombok.RequiredArgsConstructor;
import org.cfs.bookmyshow.DTO.SeatRequest;
import org.cfs.bookmyshow.Entity.Seat;
import org.cfs.bookmyshow.Service.SeatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seats")
@RequiredArgsConstructor
public class SeatController {

    private final SeatService seatService;

    @PostMapping
    public ResponseEntity<Seat> addSeat(@RequestBody SeatRequest request){
        return ResponseEntity.ok(seatService.addSeat(request));
    }

    @GetMapping
    public ResponseEntity<List<Seat>> getAllSeat(){
        return ResponseEntity.ok(seatService.getAllSeat());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Seat> getSeatById(@PathVariable Long id){
        return ResponseEntity.ok(seatService.getSeatById(id));
    }

    @GetMapping("/screen/{screenId}")
    public ResponseEntity<List<Seat>> getSeatByScreenId(@PathVariable Long screenId){
        return ResponseEntity.ok(seatService.getSeatByScreenId(screenId));
    }

}
