package com.example.atividade22042026.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Welcome {

    @GetMapping("/")
    public String mensagem(){
        return "Seja bem vindo";
    }

    @GetMapping("/dev")
    public String nomeDev(){
        return "Feito por Stephanie Miranda";
    }
}
