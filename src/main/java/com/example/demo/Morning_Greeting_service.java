package com.example.demo;

import org.springframework.stereotype.Component;

@Component("morningGreetingService")
public class Morning_Greeting_service implements Greeting_service {

    @Override
    public String Greet() {
        return "Good morning naved this is al_fiya i miss you soo much come now we can live together.";
    }
}
