package com.example.demo_testing;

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
}