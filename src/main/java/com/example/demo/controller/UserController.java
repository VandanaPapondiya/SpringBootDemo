package com.example.demo.controller;
import com.example.demo.UserEntity;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserEntity userEntity;

    public UserController(UserEntity userEntity) {
        this.userEntity = userEntity;
    }

    @GetMapping("/user")
    public UserEntity getUser()
    {
        return userEntity;
    }
}
