package com.authservicesnov.Controller;

import com.authservicesnov.Dto.APIResponse;
import com.authservicesnov.Dto.LoginDto;
import com.authservicesnov.Dto.UserDto;
import com.authservicesnov.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private AuthService authService;

    private AuthenticationManager authenticationManager;

    public AuthController(AuthService authService, AuthenticationManager authenticationManager) {
        this.authService = authService;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/register")
    public ResponseEntity<APIResponse<String>>register(@RequestBody UserDto dto){
        APIResponse<String> register = authService.register(dto);
        return new ResponseEntity<>(register, HttpStatusCode.valueOf(register.getStatus()));
    }
@PostMapping("/login")
    public ResponseEntity<APIResponse<String>> loginCheck(@RequestBody LoginDto loginDto){
        APIResponse<String> response=new APIResponse<>();
    UsernamePasswordAuthenticationToken token=new UsernamePasswordAuthenticationToken(loginDto.getUsername(),loginDto.getPassword());
    authenticationManager.authenticate(token);
    }


}
