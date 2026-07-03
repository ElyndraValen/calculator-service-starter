# Calculator Service – Starter-Projekt

**Java Fleet – Spring Boot Aufbau – Tag 6: Caching**
Von Elyndra Valen

## Was ist das?

Der Ausgangspunkt für Tag 6. Der `CalculatorService` simuliert langsame
Berechnungen (2 Sekunden Wartezeit pro Aufruf) – noch **ohne** Caching.
Deine Aufgabe: Baue Schritt für Schritt Caching ein, wie im Blogartikel
beschrieben.

Artikel: https://www.java-developer.online/tag-6-spring-boot-caching-performance/

## Voraussetzungen

- JDK 21 (empfohlen: Amazon Corretto)
- Maven 3.9+
- IDE deiner Wahl (NetBeans, IntelliJ, VSCode, Eclipse)

## Starten

```bash
mvn spring-boot:run
```

Dann im Browser testen:

```
http://localhost:8080/calc/add?a=10&b=20
http://localhost:8080/calc/subtract?a=10&b=20
```

Beobachte: Jeder Aufruf dauert ~2000ms, egal wie oft du dieselben
Parameter aufrufst.

## Deine Aufgaben (TODOs im Code)

1. **`pom.xml`** – `spring-boot-starter-cache` Dependency hinzufügen
2. **`CachingDemoApplication.java`** – `@EnableCaching` aktivieren
3. **`CalculatorService.java`** – `@Cacheable("calculations")` auf `add()` setzen
4. **Testen** – Zweiter Aufruf mit gleichen Parametern sollte sofort kommen
5. **Bug-Jagd** – Sobald du `subtract()` auch cachst: Kollidiert der
   Cache-Key mit `add()`? Warum? Löse es mit einem eigenen Key.
6. **Professionals** – Caffeine statt Simple Cache, `/stats` und
   `/clear` Endpoints, Best Practices aus dem Artikel

## Nicht weiter kommst?

Vergleiche mit dem **finalen Projekt** (`calculator-service-final.zip`)
oder schau in die Troubleshooting-Sektion des Artikels.

Viel Erfolg! 💙
