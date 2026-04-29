package com.mc.hotel.service;

import com.mc.hotel.entities.Hotel;

import java.util.List;

public interface HotelService {

    //create
    Hotel create(Hotel hotel);



    //get All
    List<Hotel> getAll();


    //get Single
    Hotel getSingle(String id);


}
