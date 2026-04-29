package com.ms.user.service.services;

import com.ms.user.service.entities.User;

import java.util.List;

public interface UserService {

    //user operations

    //create
    User saveUser(User user);

    //get All User
    List<User> getAllUser();

    //get Single user by Id
    User getUser(String userId);


}
