package com.br.fiap.contatos.contatos.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    public String HelloWorld(){
        return "Hello World";
    }


    @GetMapping("/ola")
    public String OlaMundo(){
        return "Olá, Mundo!";
    }

}




