# Data & algoritmen showcase (ADP)

Java 21, Maven, JUnit 5. Generic implementaties van lijsten en binary search, met tests, een benchmark en een live demo.

| Showcase | Datum | Onderdelen | Status |
|---|---|---|---|
| 1 | di 1 dec 2026, 20:50 | Lijsten + binary search | klaar |
| 2 | do 17 dec 2026, 18:50 | Priority queue + sorteeralgoritmes | klaar|
| 3 | do 7 jan 2027, 20:00 | Hashtables + Dijkstra | |

## Draaien

In IntelliJ: open de map, klik op "Load Maven project" als die melding komt. Daarna:

- **Tests:** rechtsklik op `src/test/java` > Run 'All Tests', of `mvn test`
- **Demo:** rechtsklik op `Moment1Demo` > Run, of `mvn compile` en `java -cp target/classes nl.han.adp.demo.Moment1Demo`
- **Benchmark:** rechtsklik op `Benchmark` > Run (duurt een paar minuten)