package com.example.order.controller;

import com.example.order.entity.CartItem;
import com.example.order.entity.User;
import com.example.order.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping
    public User addUser(@RequestBody User user) {

        return userService.addUser(user);
    }
}
