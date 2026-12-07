package com.example.demo_testing.service;

import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public String sayHello() {
        return "Hello from HelloService!";
    }

    public String getName(){
        return "My name is Lorn Sievmay";
    }

    public String getAge(){
        return "My age is 20";
    }

    public String getAddress(){
        return "My address is Phnom Penh";
    }
}