package com.pfm.controller;

import com.pfm.entity.User;
import com.pfm.service.UserService;
import jakarta.persistence.Table;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class UserController {

private final UserService userService;

@PostMapping("/user")
    public User createUser(@RequestBody User user){
        return userService.saveUSer(user);
    }

@GetMapping("/allUsers")
public List<User> getAllUsers(){
    return userService.getAll();
}
}
