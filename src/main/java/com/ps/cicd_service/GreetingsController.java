package com.ps.cicd_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class GreetingsController {
    public GreetingsController() {}

    @GetMapping("/hello")
    public String hello() {
        return "Hey!, this is a greeting from salifu";
    }
}
