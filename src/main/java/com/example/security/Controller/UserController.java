package com.example.security.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.security.Service.UserService;
import com.example.security.dto.UserDTO;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;



@RestController
@RequestMapping("/auth")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String postMethodName(@RequestBody UserDTO userDTO) {
        userService.saveUser(userDTO);
        return "User registered successfully";
    }

    @GetMapping("/user1")
    public UserDTO getMethodName(@RequestParam String name) {
       return userService.getUserByName(name);
        
    }

    
    
}
