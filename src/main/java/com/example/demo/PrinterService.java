package com.example.demo;


import org.springframework.stereotype.Component;

@Component
public class PrinterService {

    public String print() {
        return "Printing a document";
    }
}
