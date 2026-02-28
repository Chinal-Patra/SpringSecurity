package com.authservicejune.controller;

import com.authservicejune.dto.ApiResponse;
//import com.authservicejune.dto.LoginDto;
import com.authservicejune.dto.UserDto;
import com.authservicejune.service.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private AuthService service;

    private AuthenticationManager authManager;

    public AuthController(AuthService service) {
        this.service = service;

    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse>register(@RequestBody UserDto userDto){
        ApiResponse<String> response= service.register(userDto);
        return  new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));

    }

//    @PostMapping("/login")
//    public ResponseEntity<ApiResponse<String>> loginCheck(@RequestBody LoginDto loginDto){
//        ApiResponse<String> response=new ApiResponse<>();
//       try{
//           UsernamePasswordAuthenticationToken token=new UsernamePasswordAuthenticationToken(loginDto.getUsername(),loginDto.getPassword());
//           Authentication authenticate = authManager.authenticate(token);
//           if(authenticate.isAuthenticated()){
//               response.setMessage("Login Sucessful");
//               response.setStatus(200);
//               response.setData("User has logged");
//               return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
//           }
//       }catch (Exception e){
//           e.printStackTrace();
//       }
//        response.setMessage("Failed");
//        response.setStatus(401);
//        response.setData("Un-Authorized Access");
//        return new ResponseEntity<>(response, HttpStatusCode.valueOf(response.getStatus()));
//    }

}

