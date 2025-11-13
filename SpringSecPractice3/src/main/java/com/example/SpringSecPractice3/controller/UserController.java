package com.example.SpringSecPractice3.controller;

import com.example.SpringSecPractice3.model.UserModel;
import com.example.SpringSecPractice3.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public UserModel registerNewUser(@RequestBody  UserModel userModel){
        return userService.registerNewUser(userModel);
    }

    @PostMapping("/login")
   public String loginUser(@RequestBody UserModel userModel){
        return userService.loginUser(userModel);
    }
}
