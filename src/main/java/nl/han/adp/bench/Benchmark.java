package nl.han.adp.bench;

import java.util.Arrays;
import java.util.Random;
import java.util.function.IntFunction;
import java.util.function.Supplier;
import nl.han.adp.lists.DoublyLinkedList;
import nl.han.adp.lists.DynamicArrayList;
import nl.han.adp.lists.MyList;
import nl.han.adp.queue.MyPriorityQueue;
import nl.han.adp.search.BinarySearch;
import nl.han.adp.sort.Sorting;

public class Benchmark {

    private static final int RUNS = 7;
    private static final int[] SIZES = {1_000, 10_000, 100_000};

    public static void main(String[] args) {
        System.out.println("=== LIJSTEN (ms, mediaan van " + RUNS + " runs) ===");
        benchmarkList("DynamicArrayList", DynamicArrayList::new);
        benchmarkList("DoublyLinkedList", DoublyLinkedList::new);

        System.out.println();
        System.out.println("=== BINARY SEARCH (ns per zoekactie) ===");
        benchmarkSearch();

        System.out.println();
        System.out.println("=== PRIORITY QUEUE (ms, mediaan van " + RUNS + " runs) ===");
        benchmarkPriorityQueue();

        System.out.println();
        System.out.println("=== SORTEREN (ms, mediaan van " + RUNS + " runs) ===");
        benchmarkSort();
    }

    private static void benchmarkPriorityQueue() {
        System.out.printf("%-28s%12s%12s%12s%n", "operatie (n keer)", "n=1k", "n=10k", "n=100k");

        // aflopend: elke waarde is een nieuw minimum en komt meteen achteraan, niks schuift
        row("toevoegen aflopend (best)", n -> () -> {
            MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
            for (int i = n; i > 0; i--) pq.toevoegen(i);
        });
        // oplopend: elke waarde is een nieuw maximum, alles schuift een plek op
        row("toevoegen oplopend (worst)", n -> () -> {
            MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
            for (int i = 0; i < n; i++) pq.toevoegen(i);
        });
        // verwijderMinimum pakt altijd het laatste element: O(1)
        row("toev aflopend + verwMin", n -> () -> {
            MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
            for (int i = n; i > 0; i--) pq.toevoegen(i);
            while (!pq.isEmpty()) blackhole(pq.verwijderMinimum());
        });
        row("toevoegen random", n -> {
            Random random = new Random(1234);
            int[] data = new int[n];
            for (int i = 0; i < n; i++) data[i] = random.nextInt();
            return () -> {
                MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
                for (int v : data) pq.toevoegen(v);
            };
        });
    }

    private static void benchmarkSort() {
        System.out.printf("%-28s%12s%12s%12s%n", "scenario", "n=1k", "n=10k", "n=100k");
        sortRows("al gesorteerd", n -> {
            Integer[] arr = new Integer[n];
            for (int i = 0; i < n; i++) arr[i] = i;
            return arr;
        });
        sortRows("omgekeerd", n -> {
            Integer[] arr = new Integer[n];
            for (int i = 0; i < n; i++) arr[i] = n - i;
            return arr;
        });
        sortRows("random", n -> {
            Random random = new Random(1234);
            Integer[] arr = new Integer[n];
            for (int i = 0; i < n; i++) arr[i] = random.nextInt();
            return arr;
        });
    }

    // elke run sorteert een verse kopie, anders is alles na de eerste run al gesorteerd
    private static void sortRows(String scenario, IntFunction<Integer[]> data) {
        row("merge " + scenario, n -> {
            Integer[] arr = data.apply(n);
            return () -> Sorting.mergeSort(arr.clone());
        });
        row("insertion " + scenario, n -> {
            Integer[] arr = data.apply(n);
            return () -> Sorting.insertionSort(arr.clone());
        });
    }

    private static void benchmarkList(String name, Supplier<MyList<Integer>> factory) {
        System.out.println("\n" + name);
        System.out.printf("%-28s%12s%12s%12s%n", "operatie (n keer)", "n=1k", "n=10k", "n=100k");

        row("add achteraan", n -> () -> {
            MyList<Integer> l = factory.get();
            for (int i = 0; i < n; i++) l.add(i);
        });
        row("add vooraan", n -> () -> {
            MyList<Integer> l = factory.get();
            for (int i = 0; i < n; i++) l.add(0, i);
        });
        row("get(i) voor elke i", n -> {
            MyList<Integer> l = filled(factory, n);
            return () -> {
                long sum = 0;
                for (int i = 0; i < n; i++) sum += l.get(i);
                blackhole(sum);
            };
        });
        row("iterator (for-each)", n -> {
            MyList<Integer> l = filled(factory, n);
            return () -> {
                long sum = 0;
                for (int v : l) sum += v;
                blackhole(sum);
            };
        });
        row("remove(0) tot leeg", n -> () -> {
            MyList<Integer> l = filled(factory, n);
            while (!l.isEmpty()) l.remove(0);
        });
    }

    private static void benchmarkSearch() {
        System.out.printf("%-34s%12s%12s%12s%n", "scenario", "n=1k", "n=10k", "n=100k");
        int[] sizes = {1_000, 10_000, 100_000};

        searchRow("binary best case (midden)", sizes, (arr) -> arr[(arr.length - 1) / 2], false);
        searchRow("binary worst case (niet gevonden)", sizes, (arr) -> -1, false);
        searchRow("lineair worst case (niet gevonden)", sizes, (arr) -> -1, true);

        System.out.printf("%-34s", "binary op DoublyLinkedList (worst)");
        for (int n : sizes) {
            MyList<Integer> l = filled(DoublyLinkedList::new, n);
            double ns = timeNs(() -> blackhole(BinarySearch.search(l, -1)), 200);
            System.out.printf("%12.0f", ns);
        }
        System.out.println();
    }

    private interface KeyPicker {
        int pick(Integer[] arr);
    }

    private static void searchRow(String label, int[] sizes, KeyPicker picker, boolean linear) {
        System.out.printf("%-34s", label);
        for (int n : sizes) {
            Integer[] arr = new Integer[n];
            for (int i = 0; i < n; i++) arr[i] = i;
            Integer key = picker.pick(arr);
            Runnable r = linear
                    ? () -> blackhole(BinarySearch.linearSearch(arr, key))
                    : () -> blackhole(BinarySearch.search(arr, key));
            double ns = timeNs(r, linear ? 2_000 : 200_000);
            System.out.printf("%12.0f", ns);
        }
        System.out.println();
    }

    private static double timeNs(Runnable r, int reps) {
        // opwarmen voor de JIT
        for (int i = 0; i < reps; i++) r.run();
        double[] results = new double[RUNS];
        for (int run = 0; run < RUNS; run++) {
            long start = System.nanoTime();
            for (int i = 0; i < reps; i++) r.run();
            results[run] = (System.nanoTime() - start) / (double) reps;
        }
        Arrays.sort(results);
        return results[RUNS / 2];
    }

    private static void row(String label, IntFunction<Runnable> taskForN) {
        System.out.printf("%-28s", label);
        for (int n : SIZES) {
            Runnable task = taskForN.apply(n);
            System.out.printf("%12.3f", medianMs(task, n));
        }
        System.out.println();
    }

    private static double medianMs(Runnable task, int n) {
        int warmups = n >= 100_000 ? 1 : 3;
        for (int i = 0; i < warmups; i++) task.run();
        double[] results = new double[RUNS];
        for (int i = 0; i < RUNS; i++) {
            long start = System.nanoTime();
            task.run();
            results[i] = (System.nanoTime() - start) / 1_000_000.0;
        }
        Arrays.sort(results);
        return results[RUNS / 2];
    }

    private static MyList<Integer> filled(Supplier<MyList<Integer>> factory, int n) {
        MyList<Integer> l = factory.get();
        for (int i = 0; i < n; i++) l.add(i);
        return l;
    }

    private static volatile long sink;

    // anders haalt de JIT de berekening weg
    private static void blackhole(long value) {
        sink += value;
    }
}
