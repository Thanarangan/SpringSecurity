package com.thana.securitysample.Controller;

import com.thana.securitysample.Model.Users;
import com.thana.securitysample.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.security.NoSuchAlgorithmException;

@RestController
public class UserController {
    @Autowired
    UserService userservice;
    @PostMapping("/register")
    public String register(@RequestBody Users user) {
        userservice.register(user);
        return "User registered successfully";
    }

    @PostMapping("/login")
    public String login(@RequestBody Users user){
        return userservice.verify(user);
    }
}
