package com.shrikant.student_management_system.service;

import com.shrikant.student_management_system.dto.UserRequestDto;
import com.shrikant.student_management_system.exception.ResourceNotFoundException;
import com.shrikant.student_management_system.model.User;
import com.shrikant.student_management_system.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class AdminService {
    @Autowired
    private UserRepo repo;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public String addTeacher(UserRequestDto user) {
        if(repo.existsByUsername(user.getUsername())){
            User existingUser = repo.findByUsername(user.getUsername());
            existingUser.setRole("TEACHER");
            repo.save(existingUser);
            return "Teacher added Successfully";
        }
        User newuser = new User();
        newuser.setUsername(user.getUsername());
        newuser.setPassword(passwordEncoder.encode(user.getPassword()));
        newuser.setRole("TEACHER");
        repo.save(newuser);
        return "New Teacher Added";
    }

    public String deleteTeacher(int id) {
        if(repo.existsById(id)){
            repo.deleteById(id);
            return "Teacher deleted Successfully";
        }
        return "Teacher not found";

    }

    public List<User> findAll() {
        return repo.findAll();
    }

    public List<User> findByRole(String role) {
        return repo.findByRole(role);
    }

    public String demoteTeacher(int id){
        if(repo.existsById(id)){
            User  existingUser = repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("User not found"));
            existingUser.setRole("STUDENT");
            repo.save(existingUser);
            return "Teacher demoted Successfully";
        }
        return "Teacher Not Found";
    }
}
