package com.project.CareConnect.security;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import com.project.CareConnect.entity.User;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        // TEMPORARY in-memory user (simulates DB user)
        if (!"admin".equals(username)) {
            throw new UsernameNotFoundException("User not found");
        }

        User user = new User(
                1L,
                "admin",
                "admin@careconnect.com",
                "$2a$10$7bG5gkR9y7F2Pq0QeZKxB.ycE0X1NnF7D4Q1gN5CqK7J9Y5M2",
                User.Role.ADMIN
        );

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                user.isActive(),
                true,
                true,
                true,
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
        );
    }
}
