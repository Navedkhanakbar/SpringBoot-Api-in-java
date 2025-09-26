package com.example.demo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DocumentController {


    private final Printer_service printerService;


    @Autowired
    public DocumentController(@Qualifier("Laserprinter") Printer_service printerService) {
        this.printerService = printerService;
    }


    @GetMapping("/print")
    public String printing() {
        return printerService.print();
    }
}
