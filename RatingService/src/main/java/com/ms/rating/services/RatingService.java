package com.ms.rating.services;


import com.ms.rating.RatingServiceApplication;
import com.ms.rating.entities.Rating;

import java.util.List;

public interface RatingService {

    // create
    Rating create(Rating rating);


    //get All Ratings
    List<Rating> getAllRatings();


    //getAllByUserId
    List<Rating> getRatingsByUserId(String userId);


    //getAllByHotel
    List<Rating> getRatingsByHotelId(String hotelId);


}
