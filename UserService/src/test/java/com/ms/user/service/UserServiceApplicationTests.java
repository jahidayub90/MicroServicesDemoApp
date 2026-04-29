package com.ms.user.service;

import com.ms.user.service.entities.Rating;
import com.ms.user.service.external.service.RatingService;
import com.netflix.discovery.converters.Auto;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;


@SpringBootTest
class UserServiceApplicationTests {

	@Test
	void contextLoads() {
	}

//	@Auto
//	private RatingService ratingService;

//
//	@Test
//	void createRating(){
//		Rating rating = Rating.builder().rating(10).userId("").hotelId("").feedback("This is created using feign client").build();
//		ResponseEntity<Rating>  savedRating = ratingService.createRating(rating);
//        savedRating.getBody();
//		System.out.println("new rating created..");
//
//
//	}

}
