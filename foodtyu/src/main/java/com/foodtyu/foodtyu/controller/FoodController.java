package com.foodtyu.foodtyu.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FoodController {

    @GetMapping("/foods")
    public String foods() {
        return "foods";
    }
}