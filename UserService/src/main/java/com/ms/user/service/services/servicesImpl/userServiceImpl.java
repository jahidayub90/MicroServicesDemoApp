package com.ms.user.service.services.servicesImpl;


import com.ms.user.service.entities.Hotel;
import com.ms.user.service.entities.Rating;
import com.ms.user.service.entities.User;
import com.ms.user.service.exceptions.ResourceNotFoundExceptions;
import com.ms.user.service.external.service.HotelService;
import com.ms.user.service.repository.UserRepository;
import com.ms.user.service.services.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class userServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private HotelService hotelService;

    private static final Logger logger = LoggerFactory.getLogger(userServiceImpl.class);


    @Override
    public User saveUser(User user) {
        //generate Unique User Id
        String randomUserId = UUID.randomUUID().toString();
        user.setUserId(randomUserId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(String userId) {
        User user = userRepository.findById(userId).
                orElseThrow(() -> new ResourceNotFoundExceptions("User with giver id is not found on server " + userId));

        //fetch rating of the above user from Rating Service
        //http://localhost:8084/ratings/users/0cccf129-2dc2-4177-bdaf-055dd75457ad

        //ArrayList<Rating> ratingsOfUsers = restTemplate.getForObject("http://localhost:8084/ratings/users/0cccf129-2dc2-4177-bdaf-055dd75457ad",ArrayList.class);

        Rating[] ratingsOfUsers = restTemplate.getForObject("http://RATING-SERVICE/ratings/users/" + user.getUserId(),Rating[].class);
        logger.info("{} ", ratingsOfUsers);

        List<Rating> ratings = Arrays.stream(ratingsOfUsers).toList();

        //Array ko list me convert kar rahe ho jisse hum us par stream() use karke processing kar saken.

        //api call to hotel service to get Hotel
        //http://localhost:8083/hotels/97b7a75a-8cde-4224-a2e1-9b91b684b336


        List<Rating> ratingList = ratings.stream().map(rating -> {
                    //ResponseEntity<Hotel> forEntity = restTemplate.getForEntity("http://localhost:8083/hotels/" + rating.getHotelId(), Hotel.class);
                    // yeha hm port and host ko dynamic bana rhe hai jisse ko kabhi bhi kaisi bhi production pe chalega issue nhi aayegi

                    //ResponseEntity<Hotel> forEntity = restTemplate.getForEntity("http://HOTELSERVICE/hotels/" + rating.getHotelId(), Hotel.class); // comment line becoz of feign client

                    //Hotel hotel = forEntity.getBody();
                    //logger.info("Response status code: {} ", forEntity.getStatusCode());

                    Hotel hotel = hotelService.getHotel(rating.getHotelId()); // fieign client declarative approach pe kam karta hai


                    rating.setHotel(hotel);
                    return rating;

                }).collect(Collectors.toList());
               user.setRatings(ratingList); //Ab user ke andar uski sari ratings + un ratings ke corresponding hotels attach ho gaye.
               return  user;
    }
}


/* High-Level Flow (Microservices)

User Service → DB me user fetch karega.

User Service → Rating Service ko call karega → user ke sab ratings lega.

Har rating ke liye → Hotel Service ko call karega → hotel details lega.

Sabko ek hi User object me jod ke return karega.*/


