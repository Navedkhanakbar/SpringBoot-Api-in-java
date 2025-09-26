package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Mycontroller {

    private final Myservice myservice;

    @Autowired
    public Mycontroller(Myservice myservice) {
        this.myservice = myservice;
    }

    @GetMapping("/auto")
    public String home() {
        return myservice.Getmeassage();
    }


}
