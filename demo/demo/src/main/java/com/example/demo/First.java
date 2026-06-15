package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class First {
    @GetMapping("/hello")
    public String sayHello(){
        return "hello";
    }
    @GetMapping("/hello/name")
    public String sayName(){

        return "First project in intellIJ";
    }
    @GetMapping("/hello/name/addr")
    public String sayAddr(){
        return "Tiruppur";
    }
    @GetMapping("/hello/name/addr/color")
    public String sayColor(){
        return "Red";
    }
}
