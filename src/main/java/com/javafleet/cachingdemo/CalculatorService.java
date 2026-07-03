package com.javafleet.cachingdemo;

import org.springframework.stereotype.Service;

/**
 * Java Fleet - Spring Boot Aufbau - Tag 6: Caching
 * Starter-Projekt
 *
 * Dieser Service simuliert langsame Berechnungen (2 Sekunden Wartezeit).
 * Deine Aufgabe: Baue Caching ein, damit wiederholte Aufrufe mit den
 * gleichen Parametern sofort zurückkommen!
 *
 * TODO Schritt 5 (siehe Blogartikel):
 * Füge @Cacheable("calculations") über die add()-Methode ein.
 *
 * TODO (Bug-Jagd im Artikel):
 * Sobald du eine zweite Methode (subtract) mit demselben Cache-Namen
 * cachst, kollidieren die Cache-Keys! Löse das mit einem eigenen Key,
 * z.B. #root.methodName + '_' + #a + '_' + #b
 *
 * @author Elyndra Valen
 */
@Service
public class CalculatorService {

    public double add(double a, double b) {
        System.out.println("🔴 BERECHNUNG LÄUFT: " + a + " + " + b);
        simuliereAufwaendigeArbeit();
        return a + b;
    }

    public double subtract(double a, double b) {
        System.out.println("🔴 BERECHNUNG LÄUFT: " + a + " - " + b);
        simuliereAufwaendigeArbeit();
        return a - b;
    }

    private void simuliereAufwaendigeArbeit() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
