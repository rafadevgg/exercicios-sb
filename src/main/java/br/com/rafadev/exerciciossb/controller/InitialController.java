package br.com.rafadev.exerciciossb.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InitialController {

    @GetMapping("/ola")
    public String ola() {
        return "Olá, Spring Boot! (GET)";
    }

    @PostMapping("/ola")
    public String saudacao() {
        return "Olá, Spring Boot! (POST)";
    }

}