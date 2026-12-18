package nl.han.adp.demo;

import nl.han.adp.lists.DoublyLinkedList;
import nl.han.adp.lists.DynamicArrayList;
import nl.han.adp.lists.MyList;
import nl.han.adp.search.BinarySearch;

import static nl.han.adp.demo.DemoHelpers.kop;
import static nl.han.adp.demo.DemoHelpers.sink;
import static nl.han.adp.demo.DemoHelpers.time;
import static nl.han.adp.demo.DemoHelpers.vergelijk;

public class Moment1Demo {

    record Student(String naam, int nummer) { }

    public static void main(String[] args) {
//        demoGenerics();
//        demoArrayGroei();
//        demoAddVooraan();
        demoAddInHetMidden();
//        demoGetOpIndex();
//        demoBinarySearchStappen();
//        demoBinarySearchOpLinkedList();
    }

    private static void demoGenerics() {
        kop("1 Generics: dezelfde lijst, elk type");
        MyList<Integer> getallen = new DynamicArrayList<>();
        MyList<String> namen = new DoublyLinkedList<>();
        MyList<Student> studenten = new DynamicArrayList<>();

        getallen.add(42);
        namen.add("Jacky");
        studenten.add(new Student("Jacky", 1));

        System.out.println("MyList<Integer>  -> " + getallen);
        System.out.println("MyList<String>   -> " + namen);
        System.out.println("MyList<Student>  -> " + studenten);
    }

    private static void demoArrayGroei() {
        kop("2 DynamicArrayList groeit door te verdubbelen");
        DynamicArrayList<Integer> list = new DynamicArrayList<>(2);
        int vorigeCapaciteit = list.capacity();
        System.out.printf("start: size=%d, capacity=%d%n", list.size(), vorigeCapaciteit);
        for (int i = 1; i <= 17; i++) {
            list.add(i);
            if (list.capacity() != vorigeCapaciteit) {
                System.out.printf("add #%-2d -> vol! nieuwe array: capacity %d -> %d (%d elementen gekopieerd)%n",
                        i, vorigeCapaciteit, list.capacity(), i - 1);
                vorigeCapaciteit = list.capacity();
            }
        }
    }

    private static void demoAddVooraan() {
        int n = 50_000;
        kop("3 " + n + "x add(0, x): vooraan toevoegen");
        double array = time(() -> {
            MyList<Integer> l = new DynamicArrayList<>();
            for (int i = 0; i < n; i++) l.add(0, i);
        });
        double linked = time(() -> {
            MyList<Integer> l = new DoublyLinkedList<>();
            for (int i = 0; i < n; i++) l.add(0, i);
        });
        vergelijk("DynamicArrayList", array, "DoublyLinkedList", linked);
    }

    private static void demoAddInHetMidden() {
        int n = 50_000;
        kop("4 " + n + "x add(size / 2, x): in het midden toevoegen");
        double array = time(() -> {
            MyList<Integer> l = new DynamicArrayList<>();
            for (int i = 0; i < n; i++) l.add(l.size() / 2, i);
        });
        double linked = time(() -> {
            MyList<Integer> l = new DoublyLinkedList<>();
            for (int i = 0; i < n; i++) l.add(l.size() / 2, i);
        });
        vergelijk("DynamicArrayList", array, "DoublyLinkedList", linked);
    }

    private static void demoGetOpIndex() {
        int n = 30_000;
        kop("5 get(i) voor elke i, n = " + n);
        MyList<Integer> array = new DynamicArrayList<>();
        MyList<Integer> linked = new DoublyLinkedList<>();
        for (int i = 0; i < n; i++) {
            array.add(i);
            linked.add(i);
        }
        double tArray = time(() -> {
            long sum = 0;
            for (int i = 0; i < n; i++) sum += array.get(i);
            sink(sum);
        });
        double tLinked = time(() -> {
            long sum = 0;
            for (int i = 0; i < n; i++) sum += linked.get(i);
            sink(sum);
        });
        vergelijk("DynamicArrayList", tArray, "DoublyLinkedList", tLinked);
    }

    private static void demoBinarySearchStappen() {
        Integer[] data = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        kop("6 Binary search stap voor stap");
        System.out.println("data:  " + java.util.Arrays.toString(data));
        trace(data, 16);
        trace(data, 23);
        trace(data, 40);
    }

    private static void trace(Integer[] data, int key) {
        System.out.println("\nzoek " + key + ":");
        int result = BinarySearch.search(data, key, true);
        System.out.println("  resultaat: " + result);
    }

    private static void demoBinarySearchOpLinkedList() {
        int n = 100_000;
        kop("7 Binary search op array vs linked list, n = " + n + " (1000 zoekacties)");
        Integer[] array = new Integer[n];
        MyList<Integer> linked = new DoublyLinkedList<>();
        for (int i = 0; i < n; i++) {
            array[i] = i;
            linked.add(i);
        }
        // worst case uit testen
        double tArray = time(() -> {
            for (int i = 0; i < 1000; i++) sink(BinarySearch.search(array, -1));
        });
        double tLinked = time(() -> {
            for (int i = 0; i < 1000; i++) sink(BinarySearch.search(linked, -1));
        });
        vergelijk("op array", tArray, "op linked list", tLinked);
    }
}
