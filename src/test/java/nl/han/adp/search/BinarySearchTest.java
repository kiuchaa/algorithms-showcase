package nl.han.adp.search;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Random;
import nl.han.adp.lists.DoublyLinkedList;
import nl.han.adp.lists.DynamicArrayList;
import nl.han.adp.lists.MyList;
import org.junit.jupiter.api.Test;

/**
 * Reeks testen die edge cases uit een Binary Search test
 * Denk aan lege arrs, een element, oneven en even lengtes
 */
class BinarySearchTest {

    private final Integer[] even = {1, 3, 5, 7, 9, 11};
    private final Integer[] odd = {2, 4, 6, 8, 10};

    @Test
    void legeArray() {
        assertEquals(-1, BinarySearch.search(new Integer[0], 5));
    }

    @Test
    void eenElement() {
        Integer[] one = {42};
        assertEquals(0, BinarySearch.search(one, 42));
        assertEquals(-1, BinarySearch.search(one, 7));
    }

    @Test
    void vindtElkElement() {
        for (int i = 0; i < even.length; i++) {
            assertEquals(i, BinarySearch.search(even, even[i]));
        }
        for (int i = 0; i < odd.length; i++) {
            assertEquals(i, BinarySearch.search(odd, odd[i]));
        }
    }

    @Test
    void bestCaseMiddenWordtDirectGevonden() {
        // mid = 2, dus meteen raak
        assertEquals(2, BinarySearch.search(odd, 6));
    }

    @Test
    void nietGevondenVoorInTussenEnNa() {
        assertEquals(-1, BinarySearch.search(even, 0));
        assertEquals(-1, BinarySearch.search(even, 4));
        assertEquals(-1, BinarySearch.search(even, 99));
    }

    @Test
    void werktMetStrings() {
        String[] names = {"Anna", "Bram", "Daan", "Eva", "Sem"};
        assertEquals(3, BinarySearch.search(names, "Eva"));
        assertEquals(-1, BinarySearch.search(names, "Zoë"));
    }

    @Test
    void toonStappenGeeftZelfdeUitkomst() {
        assertEquals(BinarySearch.search(even, 7), BinarySearch.search(even, 7, true));
        assertEquals(-1, BinarySearch.search(even, 4, true));
    }

    @Test
    void duplicatenGevenEenGeldigeIndex() {
        Integer[] dup = {1, 2, 2, 2, 3};
        int idx = BinarySearch.search(dup, 2);
        // welke 2 maakt niet uit
        assertEquals(2, dup[idx]);
    }

    @Test
    void werktOpBeideLijsten() {
        MyList<Integer> array = new DynamicArrayList<>();
        MyList<Integer> linked = new DoublyLinkedList<>();
        for (int i = 0; i < 100; i += 2) {
            array.add(i);
            linked.add(i);
        }
        assertEquals(25, BinarySearch.search(array, 50));
        assertEquals(25, BinarySearch.search(linked, 50));
        assertEquals(-1, BinarySearch.search(array, 51));
    }

    @Test
    void zelfdeUitkomstAlsLineairZoekenOpRandomData() {
        Random random = new Random(1234);
        Integer[] data = new Integer[10_000];
        for (int i = 0; i < data.length; i++) data[i] = i * 3;
        for (int t = 0; t < 1_000; t++) {
            int key = random.nextInt(30_000);
            assertEquals(BinarySearch.linearSearch(data, key), BinarySearch.search(data, key));
        }
    }
}
