package com.example.calculadora.controller;
import com.example.calculadora.service.calculadoraService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/calculadora")
public class calculadoraControlador {
    @Autowired
    private calculadoraService calculadoraService;

    @GetMapping("/sum")
    public double sum(@RequestParam double a, @RequestParam double b ) {
        return calculadoraService.sun(a, b);
    }
    @GetMapping("/subtract")
    public double subtract(@RequestParam double a, @RequestParam double b ) {
        return calculadoraService.subtract(a, b);
    }
    @GetMapping("/multiply")
    public double multiply(@RequestParam double a, @RequestParam double b ) {
        return calculadoraService.multiply(a, b);
    }
    @GetMapping("/divide")
    public double divide(@RequestParam double a, @RequestParam double b ) {
        return calculadoraService.divide(a, b);
    }
}
