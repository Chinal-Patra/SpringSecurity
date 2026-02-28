package com.authservicesnov.Service;

import com.authservicesnov.Dto.APIResponse;
import com.authservicesnov.Dto.UserDto;
import com.authservicesnov.Entity.User;
import com.authservicesnov.Repository.UserRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    APIResponse<String> response=new APIResponse<>();
    public APIResponse<String> register(UserDto dto){
        if(userRepository.existsByUsername(dto.getUsername())){
            response.setMessage("Registration Failed");
            response.setStatus(500);
            response.setData("Username is already exist");
            return response;
        }
        if(userRepository.existsByEmail(dto.getEmail())){
            response.setMessage("Registration Failed");
            response.setStatus(500);
            response.setData("Email is already exist");
            return response;
        }
        User u=new User();
        BeanUtils.copyProperties(dto,u);
        u.setPassword(passwordEncoder.encode(dto.getPassword()));

        userRepository.save(u);
        response.setMessage("Registration Done");
        response.setStatus(201);
        response.setData("User is registered");

        return response;

    }


}
