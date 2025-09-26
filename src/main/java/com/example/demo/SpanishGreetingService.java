package com.example.demo;


import org.springframework.stereotype.Component;

@Component("spanishGreetingService")
public class SpanishGreetingService implements Greetingservices {

    @Override
    public String getgreeting() {
        return "¡Hola desde SpanishGreetingService!";
    }



}
