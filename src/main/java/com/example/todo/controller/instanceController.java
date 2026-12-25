package com.example.todo.controller;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
public class instanceController {
    @Value("${app.instance-id:LOCAL}")
    private String instanceId;
    @GetMapping("/instance")
public String getInstance() {
    return "Request handled by instance: " + instanceId;
}
    
}
