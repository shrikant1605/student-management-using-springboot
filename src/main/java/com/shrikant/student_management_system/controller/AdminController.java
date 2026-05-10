package com.shrikant.student_management_system.controller;

import com.shrikant.student_management_system.dto.UserRequestDto;
import com.shrikant.student_management_system.model.User;
import com.shrikant.student_management_system.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/admin")
@RestController
public class AdminController {
    @Autowired
    private AdminService service;
    @PostMapping("/addTeacher")
    public String addTeacher(@Valid @RequestBody UserRequestDto user){
        return service.addTeacher(user);
    }

    @DeleteMapping("/deleteUser/{id}")
    public String deleteUser(@Valid @PathVariable int id){
        return service.deleteTeacher(id);
    }

    @GetMapping("/findAll")
    public List<User> findAll(){
        return service.findAll();
    }

    @GetMapping("/findByRole/{role}")
    public List<User> findByRole(@Valid @PathVariable String role){
        return service.findByRole(role);
    }

    @PutMapping("/demoteTeacher/{id}")
    public String demoteTeacher(@Valid @PathVariable int id){
        return service.demoteTeacher(id);
    }
}
