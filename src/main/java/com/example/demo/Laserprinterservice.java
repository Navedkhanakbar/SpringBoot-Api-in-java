package com.example.demo;


import org.springframework.stereotype.Component;

@Component("Laserprinter")
public class Laserprinterservice implements Printer_service {

    @Override
    public String print() {
        return "Laserprinter is printing";
    }
}
