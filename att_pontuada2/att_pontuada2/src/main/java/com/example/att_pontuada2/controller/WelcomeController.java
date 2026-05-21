package com.example.att_pontuada2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {
    @GetMapping("/")
    public String mensagem(){
        return "Bem vindo!";
    }
}
