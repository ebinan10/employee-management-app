package com.employee.service.user;

import com.employee.model.User;

import java.util.Optional;

public interface UserService {

    void register(User user);


    Optional<User> getUserByEmail(String email);
}
