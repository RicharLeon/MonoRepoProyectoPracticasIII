package com.example.auth.controllers;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.naming.AuthenticationException;

@RestController
@CrossOrigin(origins = {"*"})
@RequiredArgsConstructor
@RequestMapping("/api/v1")

public class DemoController {

    @PostMapping(value = "/demo")
    public String welcome() {
        try {
            return "Welcome form secure endpoint";
        } catch (Exception e) {
            throw new RuntimeException("error en el token", e);
        }

    }
}
