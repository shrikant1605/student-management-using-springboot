package com.shrikant.student_management_system.repo;

import com.shrikant.student_management_system.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepo extends JpaRepository<User,Integer> {
    List<User> findByRole(String role);
    boolean existsByUsername(String username);
    User findByUsername(String username);

}
