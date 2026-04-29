package com.mc.hotel.controllers;

import com.mc.hotel.entities.Hotel;
import com.mc.hotel.service.HotelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotels")
public class HotelController {

    @Autowired
    private HotelService hotelService;

    // create
    @PostMapping
    public ResponseEntity<Hotel> createHotel(@RequestBody Hotel hotel){
        return ResponseEntity.status(HttpStatus.CREATED).body(hotelService.create(hotel));

    }

    //getSingle
    @GetMapping("/{hotelId}")
    public ResponseEntity<Hotel> getSingleHotel(@PathVariable String hotelId){
       return  ResponseEntity.status(HttpStatus.OK).body(hotelService.getSingle(hotelId));

    }


    @GetMapping
    public ResponseEntity<List<Hotel>> getAll(){
      return  ResponseEntity.ok(hotelService.getAll());

    }

}
