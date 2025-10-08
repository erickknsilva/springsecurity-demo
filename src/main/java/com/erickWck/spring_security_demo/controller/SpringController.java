package com.erickWck.spring_security_demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SpringController {

    @GetMapping("/api/message")
    @ResponseStatus(HttpStatus.OK)
    public String apiMessage ( ){
        return "Its Works";
    }

}
