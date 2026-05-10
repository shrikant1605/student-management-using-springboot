package com.shrikant.student_management_system.service;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import com.shrikant.student_management_system.model.User;
import com.shrikant.student_management_system.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    UserRepo userrepo;

    @Override
    public UserDetails loadUserByUsername(String username){
        User user = userrepo.findByUsername(username);
        if(user == null)throw new UsernameNotFoundException("User not found: " + username);

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
        );
    }

}
