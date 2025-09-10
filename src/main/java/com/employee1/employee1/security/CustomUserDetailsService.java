package com.employee1.employee1.security;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.employee1.employee1.entities.SignUp;
import com.employee1.employee1.repositoies.SignUpRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

	@Autowired
    private SignUpRepository signUpRepository;

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SignUp signup =signUpRepository.findByEmail(username)
            .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return new org.springframework.security.core.userdetails.User(
        		signup.getUsername(), signup.getPassword(), new ArrayList<>());
    }
}

