package com.noticketmaster.noticket.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/index")
public class IndexCintroller {

    @GetMapping
    public String Greeting() {
        return "SERVER IS RUNNING....... PORT: 8080";
    }
    
}
