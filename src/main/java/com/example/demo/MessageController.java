package com.example.demo;

 // <-- Notice this now matches your folder path!

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {

    // The Frontend will call this endpoint
    @GetMapping("/api/hello")
    public String sayHello() {
        return "Hello World from the Java Backend and H2 Database!";
    }
}
