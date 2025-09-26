package com.example.demo;


import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class greeating_controller {

    private final Greetingservices greetingservices;

    public greeating_controller(Greetingservices greetingservices) {
        this.greetingservices = greetingservices;
    }


    @GetMapping("/Greet")
    public String greet() {
        return greetingservices.getgreeting();
    }

}
