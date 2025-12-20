package com.example.hands_on.springboot.controller;

import com.example.hands_on.springboot.service.IUserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("users")
public class UserController {

    private final IUserService userService;

    UserController(IUserService userService) {
        this.userService = userService;
    }

    @GetMapping("/welcome/{userId}")
    public String welcome(@PathVariable String userId) {
        return userService.createUser(userId);
    }
}
