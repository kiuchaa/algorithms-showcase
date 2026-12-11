package nl.han.adp.demo;

import java.util.Arrays;
import java.util.Random;
import nl.han.adp.lists.DynamicArrayList;
import nl.han.adp.lists.MyList;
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
        demoHeapOpbouw();
        demoHeapVsGesorteerdeLijst();
        demoMergeSortStappen();
        demoSortBestCase();
        demoSortWorstCase();
        demoSortRandom();
    }

    private static void demoPriorityQueueGenerics() {
        kop("1 Priority queue: spoedeisende hulp (1 = meest urgent)");
        MyPriorityQueue<Patient> wachtrij = new MyPriorityQueue<>();
        wachtrij.add(new Patient("Snijwond", 3));
        wachtrij.add(new Patient("Hartstilstand", 1));
        wachtrij.add(new Patient("Verstuikte enkel", 4));
        wachtrij.add(new Patient("Botbreuk", 2));
        while (!wachtrij.isEmpty()) {
            System.out.println("behandel: " + wachtrij.poll());
        }
    }

    private static void demoHeapOpbouw() {
        kop("2 Min-heap in een array: ouder van i staat op (i - 1) / 2");
        MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
        for (int v : new int[]{5, 3, 8, 1, 9, 2}) {
            pq.add(v);
            System.out.printf("add %d  -> heap %s%n", v, pq);
        }
        while (!pq.isEmpty()) {
            int min = pq.poll();
            System.out.printf("poll %d -> heap %s%n", min, pq);
        }
    }

    private static void demoHeapVsGesorteerdeLijst() {
        int n = 50_000;
        kop("3 " + n + "x add + " + n + "x poll: heap vs gesorteerde lijst");
        Random random = new Random(1234);
        int[] waarden = new int[n];
        for (int i = 0; i < n; i++) waarden[i] = random.nextInt();
        double heap = time(() -> {
            MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
            for (int v : waarden) pq.add(v);
            long sum = 0;
            while (!pq.isEmpty()) sum += pq.poll();
            sink(sum);
        });
        // add zoekt de plek en schuift de rest op, poll pakt het laatste element
        double lijst = time(() -> {
            MyList<Integer> l = new DynamicArrayList<>();
            for (int v : waarden) {
                int i = 0;
                while (i < l.size() && l.get(i) > v) i++;
                l.add(i, v);
            }
            long sum = 0;
            while (!l.isEmpty()) sum += l.remove(l.size() - 1);
            sink(sum);
        });
        vergelijk("MyPriorityQueue", heap, "gesorteerde lijst", lijst);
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
