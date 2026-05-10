package com.shrikant.student_management_system.service;

import com.shrikant.student_management_system.dto.UserRequestDto;
import com.shrikant.student_management_system.model.User;
import com.shrikant.student_management_system.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepo repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String registerUser(UserRequestDto newUser) {
        if(repo.existsByUsername(newUser.getUsername())) {
            return "User already exists";
        }
        User addUser = new User();
        addUser.setUsername(newUser.getUsername());
        addUser.setPassword(passwordEncoder.encode(newUser.getPassword()));
        addUser.setRole("STUDENT");
        repo.save(addUser);
        return "User registered successfully";
    }

    public String updateUser(UserRequestDto newUser) {
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        if(!currentUsername.equals(newUser.getUsername())) {
            return "Unauthorized to update this user";
        }
        if(repo.existsByUsername(newUser.getUsername())) {
        User newUser1 = repo.findByUsername(newUser.getUsername());
        newUser1.setPassword(passwordEncoder.encode(newUser.getPassword()));
        repo.save(newUser1);
            return "User updated successfully";
        }
        return "User not found!!";
    }

    public String deleteUser(int id) {
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        if(repo.existsById(id)){
            User user = repo.findById(id).orElse(null);
            if(user != null && !user.getUsername().equals(currentUsername) && !currentUsername.equals("admin")) { // Simplified check
                return "Unauthorized to delete this user";
            }
            repo.deleteById(id);
            return "User deleted successfully";
        }
        return "User not found!!";
    }
    public List<User> findAll() {
        return repo.findAll();
    }
}
