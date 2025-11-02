package com.employee.controller;

import com.employee.model.Login;
import com.employee.model.User;
import com.employee.service.JWTService;
import com.employee.service.user.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@RequestMapping("/")
@Controller
public class AuthController {

    @Autowired
   public UserService userService;

    @Autowired
    public JWTService jwtService;

    @Autowired
    public AuthenticationManager authenticationManager;

   @PostMapping("register")
    public ResponseEntity<User> register(@RequestBody User user){
        userService.register(user);
        return ResponseEntity.ok(user);
    }

    @PostMapping("login")
    public ResponseEntity<String> login(@RequestBody Login login){
       authenticationManager.authenticate(
               new UsernamePasswordAuthenticationToken(login.getEmail(),login.getPassword())
       );
       final Optional<User> userDetails = userService.getUserByEmail(login.getEmail());
       String jwt = jwtService.generateToken(userDetails);
       return ResponseEntity.ok(jwt);
    }
}
