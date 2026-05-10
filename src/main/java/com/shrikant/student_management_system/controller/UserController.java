package com.shrikant.student_management_system.controller;

import com.shrikant.student_management_system.dto.UserRequestDto;
import com.shrikant.student_management_system.model.User;
import com.shrikant.student_management_system.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService service;

    @PostMapping("/register")
    public String registerUser(@Valid @RequestBody UserRequestDto user){
        UserRequestDto newUser = new UserRequestDto();
        newUser.setUsername(user.getUsername());
        newUser.setPassword(user.getPassword());
        return service.registerUser(newUser);
    }

    @PutMapping("/update")
    public String updateUser(@Valid @RequestBody UserRequestDto user){
        UserRequestDto newUser = new UserRequestDto();
        newUser.setUsername(user.getUsername());
        newUser.setPassword(user.getPassword());
        return service.updateUser(newUser);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(@Valid @PathVariable int id){
        return service.deleteUser(id);
    }
}
