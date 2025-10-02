package com.example.demo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@RestController
public class Greeting_controller {


    @Autowired
    private Map<String,Greeting_service> greetingServiceMap;


    @GetMapping("/greet")
    public String greet(@RequestParam String type) {
        String beanName = type+"GreetingService";
        Greeting_service service = greetingServiceMap.get(beanName);

        if (service == null) {
            return "no greeting for type: " + type;
        }

        return service.Greet();

    }

    @GetMapping("/salam/{type}")
    public String Salam(@PathVariable String type) {

        String beanname = type+"GreetingService";
        Greeting_service service = greetingServiceMap.get(beanname);

        if (service == null) {
            return "no greeting for type: "+ type;
        }

        return service.Greet();
    }

}
