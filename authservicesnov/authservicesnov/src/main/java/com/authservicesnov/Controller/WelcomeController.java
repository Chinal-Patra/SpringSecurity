package com.authservicesnov.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/msg")
public class WelcomeController {
    @GetMapping("/hello")
    public String print(){
        return "Hello I am Chinal";
    }
    @GetMapping("/hi")
    public String hi(){
        return "Hiiiiiiiiiiiiiii";
    }
}
