package com.example.demo_testing.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo_testing.service.HelloService;

@RestController
@RequestMapping("/api")
public class HelloController {

    private final HelloService helloService;

    public HelloController(HelloService helloService) {
        this.helloService = helloService;
    }

    @GetMapping("/hello")
    public String hello() {
        return helloService.sayHello();
    }  

    @GetMapping("/name")
    public String getName(){
        return helloService.getName();
    }

    @GetMapping("/age")
    public String getAge(){
        return helloService.getAge();
    }

    @GetMapping("/address")
    public String getAddress(){
        return helloService.getAddress();
    }

}