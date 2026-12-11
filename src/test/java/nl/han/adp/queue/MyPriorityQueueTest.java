package nl.han.adp.queue;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Random;
import org.junit.jupiter.api.Test;

/**
 * Edge cases van de heap: lege queue, groeien voorbij de capaciteit,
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
        assertThrows(NoSuchElementException.class, pq::peek);
        assertThrows(NoSuchElementException.class, pq::poll);
    }

    @Test
    void nullWordtGeweigerd() {
        assertThrows(IllegalArgumentException.class, () -> new MyPriorityQueue<Integer>().add(null));
    }

    @Test
    void peekHaaltNietsWeg() {
        MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
        pq.add(5);
        pq.add(1);
        assertEquals(1, pq.peek());
        assertEquals(2, pq.size());
    }

    @Test
    void pollGeeftKleinsteEerst() {
        MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
        for (int v : new int[]{5, 3, 8, 1, 9, 2}) pq.add(v);
        for (int v : new int[]{1, 2, 3, 5, 8, 9}) assertEquals(v, pq.poll());
        assertTrue(pq.isEmpty());
    }

    @Test
    void duplicatenBlijvenBehouden() {
        MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
        for (int v : new int[]{2, 2, 1, 2, 1}) pq.add(v);
        for (int v : new int[]{1, 1, 2, 2, 2}) assertEquals(v, pq.poll());
    }

    @Test
    void groeitVoorbijStartCapaciteit() {
        MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
        for (int i = 100; i > 0; i--) pq.add(i);
        assertEquals(100, pq.size());
        for (int i = 1; i <= 100; i++) assertEquals(i, pq.poll());
    }

    @Test
    void werktMetStrings() {
        MyPriorityQueue<String> pq = new MyPriorityQueue<>();
        pq.add("Sem");
        pq.add("Anna");
        pq.add("Eva");
        assertEquals("Anna", pq.poll());
        assertEquals("Eva", pq.poll());
    }

    @Test
    void zelfdeVolgordeAlsSortOpRandomData() {
        Random random = new Random(1234);
        Integer[] data = new Integer[10_000];
        MyPriorityQueue<Integer> pq = new MyPriorityQueue<>();
        for (int i = 0; i < data.length; i++) {
            data[i] = random.nextInt(1_000);
            pq.add(data[i]);
        }
        Arrays.sort(data);
        for (Integer v : data) assertEquals(v, pq.poll());
    }
}
