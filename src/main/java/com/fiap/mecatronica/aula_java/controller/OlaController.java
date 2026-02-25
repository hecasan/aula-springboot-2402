package com.fiap.mecatronica.aula_java.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/ola")
public class OlaController {
    @GetMapping
    public String sayHello() {
        return "Olá, olá!";
    }
}