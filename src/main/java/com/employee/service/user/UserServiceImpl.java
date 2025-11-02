package com.employee.service.user;

import com.employee.error.ResourceNotFound;
import com.employee.model.User;
import com.employee.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void register(User user) {
       boolean userValue =  userRepository.findByEmail(user.email).isPresent();
        if (userValue){
            throw new ResourceNotFound("email already exist");
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
    }




    @Override
    public Optional<User> getUserByEmail(String email)  {
       Optional<User> user = userRepository.findByEmail(email);
       if(user.isEmpty()){
           throw new ResourceNotFound("user not found");
       }
        return user;
    }
}
