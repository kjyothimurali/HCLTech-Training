package com.cvr.carapp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RequestMapping("car")
@RestController
public class CarController {
    public CarController() {
        System.out.println("CarController created");
    }
    @GetMapping
    public String getCar() {
        return "<h1>This is a car<h1>";
    }
    
}