package com.javafleet.cachingdemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Java Fleet - Spring Boot Aufbau - Tag 6: Caching
 * Starter-Projekt
 *
 * Teste hier die Performance-Unterschiede mit/ohne Cache:
 * http://localhost:8080/calc/add?a=10&b=20
 * http://localhost:8080/calc/subtract?a=10&b=20
 *
 * @author Elyndra Valen
 */
@RestController
@RequestMapping("/calc")
public class CalculatorController {

    @Autowired
    private CalculatorService calculatorService;

    @GetMapping("/add")
    public String add(@RequestParam double a, @RequestParam double b) {
        long start = System.currentTimeMillis();
        double result = calculatorService.add(a, b);
        long duration = System.currentTimeMillis() - start;
        return "Ergebnis: " + result + " | Dauer: " + duration + "ms";
    }

    @GetMapping("/subtract")
    public String subtract(@RequestParam double a, @RequestParam double b) {
        long start = System.currentTimeMillis();
        double result = calculatorService.subtract(a, b);
        long duration = System.currentTimeMillis() - start;
        return "Ergebnis: " + result + " | Dauer: " + duration + "ms";
    }

    // TODO Schritt 4 der PROFESSIONALS-Sektion (siehe Blogartikel):
    // Baue hier einen /stats Endpoint für Cache-Statistiken (Caffeine)
    // und einen /clear Endpoint für @CacheEvict.
}
