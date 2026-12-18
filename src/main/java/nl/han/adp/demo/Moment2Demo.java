package nl.han.adp.demo;

import java.util.Arrays;
import java.util.Random;
import nl.han.adp.queue.MyPriorityQueue;
import nl.han.adp.sort.Sorting;

import static nl.han.adp.demo.DemoHelpers.kop;
import static nl.han.adp.demo.DemoHelpers.sink;
import static nl.han.adp.demo.DemoHelpers.time;
import static nl.han.adp.demo.DemoHelpers.vergelijk;

public class Moment2Demo {

    record Patient(String naam, int urgentie) implements Comparable<Patient> {
        @Override
        public int compareTo(Patient o) {
            return Integer.compare(urgentie, o.urgentie);
        }
    }

    public static void main(String[] args) {
        demoPriorityQueueGenerics();
        demoLijstOpbouw();
        demoPriorityQueueBestWorst();
        demoMergeSortStappen();
        demoSortBestCase();
        demoSortWorstCase();
        demoSortRandom();
    }

    private static void demoPriorityQueueGenerics() {
        kop("1 Priority queue: spoedeisende hulp (1 = meest urgent, gelijk = wie eerst kwam)");
        MyPriorityQueue<Patient> wachtrij = new MyPriorityQueue<>();
        wachtrij.toevoegen(new Patient("Snijwond", 3));
        wachtrij.toevoegen(new Patient("Hartstilstand", 1));
        wachtrij.toevoegen(new Patient("Verstuikte enkel", 4));
        wachtrij.toevoegen(new Patient("Botbreuk", 2));
        wachtrij.toevoegen(new Patient("Brandwond", 2));
        while (!wachtrij.isEmpty()) {
            System.out.println("behandel: " + wachtrij.verwijderMinimum());
        }
    }

    private static void demoLijstOpbouw() {
        kop("2 Gesorteerde lijst: groot -> klein, het minimum staat achteraan");
        MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
        for (int v : new int[]{5, 3, 8, 1, 9, 2}) {
            pq.toevoegen(v);
            System.out.printf("toevoegen %d        -> %s%n", v, pq);
        }
        while (!pq.isEmpty()) {
            int min = pq.verwijderMinimum();
            System.out.printf("verwijderMinimum %d -> %s%n", min, pq);
        }
    }

    private static void demoPriorityQueueBestWorst() {
        int n = 20_000;
        kop("3 Priority queue best vs worst case, n = " + n);

        double addBest = time(() -> {
            MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
            for (int i = n; i > 0; i--) pq.toevoegen(i);
        });

        double addWorst = time(() -> {
            MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
            for (int i = 0; i < n; i++) pq.toevoegen(i);
        });
        System.out.println("toevoegen: aflopend (best) vs oplopend (worst)");
        vergelijk("toevoegen best", addBest, "toevoegen worst", addWorst);

        // verwijderMinimum pakt altijd het laatste element: O(1), wat er ook in zit
        double del = time(() -> {
            MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
            for (int i = n; i > 0; i--) pq.toevoegen(i);
            while (!pq.isEmpty()) sink(pq.verwijderMinimum());
        });
        System.out.println("\naflopend toevoegen + alles verwijderMinimum (verwijderMinimum is altijd O(1))");
        vergelijk("toevoegen best", addBest, "+ verwijderMinimum", del);
    }

    private static void demoMergeSortStappen() {
        Integer[] data = {38, 27, 43, 3, 9, 82, 10};
        kop("4 Merge sort stap voor stap");
        System.out.println("data:  " + Arrays.toString(data));
        Sorting.mergeSort(data, true);
        System.out.println("klaar: " + Arrays.toString(data));
    }

    private static void demoSortBestCase() {
        int n = 20_000;
        kop("5 Al gesorteerd, n = " + n + " (best case insertion sort)");
        Integer[] data = new Integer[n];
        for (int i = 0; i < n; i++) data[i] = i;
        vergelijkSorts(data);
    }

    private static void demoSortWorstCase() {
        int n = 20_000;
        kop("6 Omgekeerd gesorteerd, n = " + n + " (worst case insertion sort)");
        Integer[] data = new Integer[n];
        for (int i = 0; i < n; i++) data[i] = n - i;
        vergelijkSorts(data);
    }

    private static void demoSortRandom() {
        int n = 20_000;
        kop("7 Random data, n = " + n);
        Random random = new Random(1234);
        Integer[] data = new Integer[n];
        for (int i = 0; i < n; i++) data[i] = random.nextInt();
        vergelijkSorts(data);
    }

    // elke run sorteert een verse kopie, anders is de tweede run al gesorteerd
    private static void vergelijkSorts(Integer[] data) {
        double merge = time(() -> Sorting.mergeSort(data.clone()));
        double insertion = time(() -> Sorting.insertionSort(data.clone()));
        vergelijk("merge sort", merge, "insertion sort", insertion);
    }
}
