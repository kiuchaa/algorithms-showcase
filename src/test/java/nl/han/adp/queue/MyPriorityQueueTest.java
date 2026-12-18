package nl.han.adp.queue;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Random;
import org.junit.jupiter.api.Test;

/**
 * Edge cases van de priority queue: lege queue, groeien voorbij de capaciteit,
 * duplicaten en willekeurige volgordes.
 */
class MyPriorityQueueTest {

    @Test
    void nieuweQueueIsLeeg() {
        MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
        assertTrue(pq.isEmpty());
        assertEquals(0, pq.size());
    }

    @Test
    void legeQueueGooitException() {
        MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
        assertThrows(NoSuchElementException.class, pq::bekijkMinimum);
        assertThrows(NoSuchElementException.class, pq::verwijderMinimum);
    }

    @Test
    void nullWordtGeweigerd() {
        assertThrows(IllegalArgumentException.class, () -> new MyPriorityQueue<Integer>().toevoegen(null));
    }

    @Test
    void bekijkMinimumHaaltNietsWeg() {
        MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
        pq.toevoegen(5);
        pq.toevoegen(1);
        assertEquals(1, pq.bekijkMinimum());
        assertEquals(2, pq.size());
    }

    @Test
    void verwijderMinimumGeeftKleinsteEerst() {
        MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
        for (int v : new int[]{5, 3, 8, 1, 9, 2}) pq.toevoegen(v);
        for (int v : new int[]{1, 2, 3, 5, 8, 9}) assertEquals(v, pq.verwijderMinimum());
        assertTrue(pq.isEmpty());
    }

    @Test
    void duplicatenBlijvenBehouden() {
        MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
        for (int v : new int[]{2, 2, 1, 2, 1}) pq.toevoegen(v);
        for (int v : new int[]{1, 1, 2, 2, 2}) assertEquals(v, pq.verwijderMinimum());
    }

    @Test
    void groeitVoorbijStartCapaciteit() {
        MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
        for (int i = 100; i > 0; i--) pq.toevoegen(i);
        assertEquals(100, pq.size());
        for (int i = 1; i <= 100; i++) assertEquals(i, pq.verwijderMinimum());
    }

    @Test
    void werktMetStrings() {
        MyPriorityQueue<String> pq = new MyPriorityQueue<>();
        pq.toevoegen("Sem");
        pq.toevoegen("Anna");
        pq.toevoegen("Eva");
        assertEquals("Anna", pq.verwijderMinimum());
        assertEquals("Eva", pq.verwijderMinimum());
    }

    @Test
    void zelfdeVolgordeAlsSortOpRandomData() {
        Random random = new Random(1234);
        Integer[] data = new Integer[10_000];
        MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
        for (int i = 0; i < data.length; i++) {
            data[i] = random.nextInt(1_000);
            pq.toevoegen(data[i]);
        }
        Arrays.sort(data);
        for (Integer v : data) assertEquals(v, pq.verwijderMinimum());
    }

    record Patient(String naam, int urgentie) implements Comparable<Patient> {
        @Override
        public int compareTo(Patient o) {
            return Integer.compare(urgentie, o.urgentie);
        }
    }

    @Test
    void gelijkePrioriteitEerstToegevoegdEerst() {
        MyPriorityQueue<Patient> pq = new MyPriorityQueue<>();
        String[] namen = {"A", "B", "C", "D", "E", "F", "G", "H"};
        for (String naam : namen) pq.toevoegen(new Patient(naam, 2));
        pq.toevoegen(new Patient("urgent", 1));
        assertEquals("urgent", pq.verwijderMinimum().naam());
        for (String naam : namen) assertEquals(naam, pq.verwijderMinimum().naam());
    }

    @Test
    void gelijkePrioriteitBlijftOpVolgordeTussenAndereDoor() {
        MyPriorityQueue<Patient> pq = new MyPriorityQueue<>();
        pq.toevoegen(new Patient("a3", 3));
        pq.toevoegen(new Patient("a1", 1));
        pq.toevoegen(new Patient("b3", 3));
        pq.toevoegen(new Patient("b1", 1));
        pq.toevoegen(new Patient("c3", 3));
        for (String naam : new String[]{"a1", "b1", "a3", "b3", "c3"}) {
            assertEquals(naam, pq.verwijderMinimum().naam());
        }
    }
}
