package com.example.demo;


import org.springframework.stereotype.Component;

@Component("eveningGreetingService")
public class Evening_Greeting_service implements Greeting_service{

    @Override
    public String Greet() {
        return "Good evening Naved let's go sleep it's getting late.";
    }
}
