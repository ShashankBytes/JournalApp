package com.shashank.journalApp.controller;

import com.shashank.journalApp.entity.User;
import com.shashank.journalApp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    UserService userService;
    @GetMapping("/health-check")
    public String healthCheck(){
        return "Health Check Running Successfully";
    }

    @PostMapping("/create-user")
    public void createUser(@RequestBody User user){
        userService.saveNewUser(user);
    }
}
