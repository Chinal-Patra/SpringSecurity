package com.authservicejune.service;

import com.authservicejune.dto.ApiResponse;
import com.authservicejune.dto.UserDto;
import com.authservicejune.entity.User;
import com.authservicejune.repository.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public ApiResponse<String> register(UserDto dto){
        ApiResponse<String> response=new ApiResponse<>();
        if(userRepository.existsByUsername(dto.getUsername())){
            response.setMessage("Error");
            response.setData("Username Exists");
            response.setStatus(500);
            return response;
        }
        if(userRepository.existsByEmail(dto.getEmail())){
            response.setMessage("Error");
            response.setData("Email Exists");
            response.setStatus(500);
            return response;
        }
        User u=new User();
        BeanUtils.copyProperties(dto,u);
        u.setPassword(passwordEncoder.encode(dto.getPassword()));
        userRepository.save(u);
        response.setMessage("Done");
        response.setData("User Created");
        response.setStatus(201);
        return response;
    }
}
