package nl.han.adp.lists;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * De volgende set aan tests zijn bedoeld om de edge-cases uit te testen
 * Voorbeelden kan zijn: lege lijst, eerste/laatswte positie of een verkeerd berekende middelste waarde/index.
 */
abstract class MyListTest {

    protected abstract <T> MyList<T> createList();

    @Test
    void nieuweLijstIsLeeg() {
        MyList<Integer> list = createList();
        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
    }

    @Test
    void addAchteraanBehoudtVolgorde() {
        MyList<Integer> list = createList();
        for (int i = 0; i < 5; i++) list.add(i);
        assertEquals(5, list.size());
        for (int i = 0; i < 5; i++) assertEquals(i, list.get(i));
    }

    @Test
    void addVooraanEnInHetMidden() {
        MyList<String> list = createList();
        list.add("b");
        list.add(0, "a");
        list.add("d");
        list.add(2, "c");
        list.add(4, "e");
        assertEquals("[a, b, c, d, e]", list.toString());
    }

    @Test
    void groeitVoorbijStartcapaciteit() {
        MyList<Integer> list = createList();
        for (int i = 0; i < 1_000; i++) list.add(i);
        assertEquals(1_000, list.size());
        assertEquals(999, list.get(999));
    }

    @Test
    void setVervangtEnGeeftOudeWaarde() {
        MyList<String> list = createList();
        list.add("x");
        assertEquals("x", list.set(0, "y"));
        assertEquals("y", list.get(0));
    }

    @Test
    void removeVooraanMiddenAchteraan() {
        MyList<Integer> list = createList();
        for (int i = 0; i < 5; i++) list.add(i);
        assertEquals(0, list.remove(0));
        assertEquals(3, list.remove(2));
        assertEquals(4, list.remove(2));
        assertEquals("[1, 2]", list.toString());
        assertEquals(2, list.size());
    }

    @Test
    void removeTotLeegEnDaarnaWeerToevoegen() {
        MyList<Integer> list = createList();
        list.add(1);
        list.remove(0);
        assertTrue(list.isEmpty());
        list.add(2);
        assertEquals(2, list.get(0));
    }

    @Test
    void indexOfEnContains() {
        MyList<String> list = createList();
        list.add("appel");
        list.add("peer");
        list.add(null);
        assertEquals(1, list.indexOf("peer"));
        assertEquals(2, list.indexOf(null));
        assertEquals(-1, list.indexOf("kiwi"));
        assertTrue(list.contains("appel"));
        assertFalse(list.contains("kiwi"));
    }

    @Test
    void ongeldigeIndexGooitException() {
        MyList<Integer> list = createList();
        list.add(1);
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(5));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(3, 9));
    }

    @Test
    void iteratorLooptAlleElementenAf() {
        MyList<Integer> list = createList();
        for (int i = 1; i <= 4; i++) list.add(i);
        int sum = 0;
        for (int v : list) sum += v;
        assertEquals(10, sum);
    }

    @Test
    void clearMaaktLijstLeeg() {
        MyList<Integer> list = createList();
        list.add(1);
        list.add(2);
        list.clear();
        assertEquals(0, list.size());
        assertEquals("[]", list.toString());
    }

    record Student(String naam, int nummer) { }

    @Test
    void werktMetEigenType() {
        MyList<Student> list = createList();
        list.add(new Student("Jacky", 1));
        list.add(new Student("Sam", 2));
        assertEquals(1, list.indexOf(new Student("Sam", 2)));
    }
}

// Test op de dynamische grootte wanneer het max aantal wordt overschreden
class DynamicArrayListTest extends MyListTest {
    @Override
    protected <T> MyList<T> createList() {
        // klein, zodat de groei ook getest wordt
        return new DynamicArrayList<>(2);
    }

    @Test
    void capaciteitVerdubbelt() {
        DynamicArrayList<Integer> list = new DynamicArrayList<>(2);
        list.add(1);
        list.add(2);
        assertEquals(2, list.capacity());
        list.add(3);
        assertEquals(4, list.capacity());
    }
}

// Test op een List of er correct van de HEAD en TAIL wordt afgehaald + waarde
class DoublyLinkedListTest extends MyListTest {
    @Override
    protected <T> MyList<T> createList() {
        return new DoublyLinkedList<>();
    }

    @Test
    void addFirstEnRemoveLast() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        list.addFirst(2);
        list.addFirst(1);
        list.addLast(3);
        assertEquals(3, list.removeLast());
        assertEquals(1, list.removeFirst());
        assertEquals("[2]", list.toString());
    }
}
