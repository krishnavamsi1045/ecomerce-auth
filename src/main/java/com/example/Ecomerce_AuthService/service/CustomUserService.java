package com.example.Ecomerce_AuthService.service;

import com.example.Ecomerce_AuthService.model.User;
import com.example.Ecomerce_AuthService.model.UserInfo;
import com.example.Ecomerce_AuthService.repositary.UserRepositary;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserService implements UserDetailsService {


    private final UserRepositary userRepositary;
    public CustomUserService(UserRepositary userRepositary){
        this.userRepositary = userRepositary;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       User user = userRepositary.findByEmail(username).orElseThrow(
               ()-> new UsernameNotFoundException("user with email not found")
       );

       return new UserInfo(user);


    }
}
