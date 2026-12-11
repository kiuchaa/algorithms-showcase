# Data & algoritmen showcase (ADP)

Java 21, Maven, JUnit 5. Generic implementaties van lijsten en binary search, met tests, een benchmark en een live demo.

| Showcase | Datum | Onderdelen | Status |
|---|---|---|---|
| 1 | di 1 dec 2026, 20:50 | Lijsten + binary search | klaar |
| 2 | do 17 dec 2026, 18:50 | Priority queue + hash table | |
| 3 | do 7 jan 2027, 20:00 | Sorteeralgoritmes | |
| 4 | di 19 jan 2027, 20:50 | Dijkstra + graaf | |

## Projectstructuur

```
src/main/java/nl/han/adp/
  lists/MyList.java            interface voor beide lijsten
  lists/DynamicArrayList.java  lijst 1: array die verdubbelt
  lists/DoublyLinkedList.java  lijst 2: dubbel gelinkte lijst
  search/BinarySearch.java     binary search (op array en op MyList) + lineair als referentie
  queue/MyPriorityQueue.java   priority queue als binary min-heap in een array
  sort/Sorting.java            merge sort + insertion sort
  bench/Benchmark.java         meet execution time bij n = 1k, 10k, 100k
  demo/Moment1Demo.java        live demo voor showcase 1 (7 blokken, ~2 sec)
  demo/Moment2Demo.java        live demo voor priority queue + sorteren (7 blokken, ~2 sec)
src/test/java/nl/han/adp/
  lists/MyListTest.java        1 abstracte testset, draait op beide lijsten
  search/BinarySearchTest.java
  queue/MyPriorityQueueTest.java
  sort/SortingTest.java
moment1.excalidraw             11 frames voor showcase 1
benchmark-resultaten.txt       meetresultaten (MacBook, 30 nov 2026)
```

## Draaien

In IntelliJ: open de map, klik op "Load Maven project" als die melding komt. Daarna:

- **Tests:** rechtsklik op `src/test/java` > Run 'All Tests', of `mvn test`
- **Demo:** rechtsklik op `Moment1Demo` > Run, of `mvn compile` en `java -cp target/classes nl.han.adp.demo.Moment1Demo`
- **Benchmark:** rechtsklik op `Benchmark` > Run (duurt een paar minuten)

De getallen in deze README en in `benchmark-resultaten.txt` zijn gemeten op een MacBook (laatste run: 11 december 2026).