package com.example.demo;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("Inkprinter")
@Primary
public class InkprinterService implements Printer_service {

    @Override
    public String print() {
        return "Inkprinter is printing";
    }

}
