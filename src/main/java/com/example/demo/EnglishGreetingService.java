package com.example.demo;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("englishGreetingService")
@Primary
public class EnglishGreetingService implements Greetingservices{

    @Override
    public String getgreeting() {
        return "Hello from englishgreetingservice";
    }
}
