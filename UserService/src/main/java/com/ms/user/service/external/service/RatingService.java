package com.ms.user.service.external.service;

import com.ms.user.service.entities.Rating;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

//@Service

@FeignClient(name = "RATING-SERVICE")
public interface  RatingService {


    //Get

    //Post
    @PostMapping("/ratings")
    public ResponseEntity<Rating> createRating(Rating values);


    //Put
    @PutMapping("/ratings/{ratingId}")
    public ResponseEntity<Rating> updateRating(@PathVariable("ratingId")String ratingId, Rating rating);


    // deleteRating
    @DeleteMapping("/ratings/{ratingId}")
    public void deleteRating(@PathVariable String ratingId);



     //Upper jo bana hua hai method isi ko boltey hai declarative approach


}
