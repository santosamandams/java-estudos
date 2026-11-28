package br.com.estudos.primeiro_projeto_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/api/hello")
    public String hello(){
        return "Olá! Minha primeira API com Spring Boot.";
    }

    @GetMapping("/api/status")
    public String status(){ return "Aplicaçao está funcionando ";}

    @GetMapping("/api/versao")
    public String version(){ return "Versao 1.0.1";}
}
