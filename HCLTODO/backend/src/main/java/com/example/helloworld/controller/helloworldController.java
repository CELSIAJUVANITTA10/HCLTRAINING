package com.example.helloworld.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
@RestController
public class helloworldController {
    @GetMapping("/hellocelsia")
    String sayHello(){
        return "Hello World!";
    }


}
