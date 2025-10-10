package com.erickWck.spring_security_demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
public class SpringController {

    @CrossOrigin(origins = "http://localhost:5500", methods = RequestMethod.GET)
    @GetMapping("/api/message")
    @ResponseStatus(HttpStatus.OK)
    public String apiMessage() {
        return "Its Works";
    }


    @GetMapping("/api/admin")
    @ResponseStatus(HttpStatus.OK)
    public String admin() {
        return "Permitidos apenas para roles admin.";
    }


}
