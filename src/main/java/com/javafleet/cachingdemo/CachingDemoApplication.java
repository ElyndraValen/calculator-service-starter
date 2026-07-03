package com.javafleet.cachingdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Java Fleet - Spring Boot Aufbau - Tag 6: Caching
 * Starter-Projekt
 *
 * TODO Schritt 2 (siehe Blogartikel):
 * Aktiviere Caching mit @EnableCaching direkt an dieser Klasse!
 *
 * @author Elyndra Valen
 */
@SpringBootApplication
public class CachingDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(CachingDemoApplication.class, args);
    }
}
