package nl.han.adp.sort;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;
import java.util.function.Consumer;
import org.junit.jupiter.api.Test;

/**
 * Beide sorteeralgoritmes krijgen dezelfde edge cases: leeg, een element,
 * al gesorteerd (best case insertion), omgekeerd (worst case insertion), duplicaten en random.
 */
class SortingTest {

    private static void checkBeide(Integer[] input) {
        Integer[] verwacht = input.clone();
        Arrays.sort(verwacht);
        check(input, verwacht, Sorting::mergeSort);
        check(input, verwacht, Sorting::insertionSort);
    }

    private static void check(Integer[] input, Integer[] verwacht, Consumer<Integer[]> sort) {
        Integer[] kopie = input.clone();
        sort.accept(kopie);
        assertArrayEquals(verwacht, kopie);
    }

    @Test
    void legeArray() {
        checkBeide(new Integer[0]);
    }

    @Test
    void eenElement() {
        checkBeide(new Integer[]{42});
    }

    @Test
    void alGesorteerd() {
        checkBeide(new Integer[]{1, 2, 3, 4, 5, 6});
    }

    @Test
    void omgekeerd() {
        checkBeide(new Integer[]{6, 5, 4, 3, 2, 1});
    }

    @Test
    void evenEnOnevenLengte() {
        checkBeide(new Integer[]{3, 1, 2});
        checkBeide(new Integer[]{4, 3, 1, 2});
    }

    @Test
    void duplicatenEnNegatief() {
        checkBeide(new Integer[]{3, -1, 3, 0, -1, 3});
    }

    @Test
    void randomData() {
        Random random = new Random(1234);
        Integer[] data = new Integer[5_000];
        for (int i = 0; i < data.length; i++) data[i] = random.nextInt(1_000);
        checkBeide(data);
    }

    @Test
    void werktMetStrings() {
        String[] names = {"Sem", "Anna", "Eva", "Bram", "Daan"};
        Sorting.mergeSort(names);
        assertArrayEquals(new String[]{"Anna", "Bram", "Daan", "Eva", "Sem"}, names);
    }

    record Student(String naam, int cijfer) implements Comparable<Student> {
        @Override
        public int compareTo(Student o) {
            return Integer.compare(cijfer, o.cijfer);
        }
    }

    @Test
    void beideZijnStabiel() {
        Student[] input = {new Student("A", 7), new Student("B", 6), new Student("C", 7), new Student("D", 6)};
        Student[] verwacht = {input[1], input[3], input[0], input[2]};
        Student[] merge = input.clone();
        Student[] insertion = input.clone();
        Sorting.mergeSort(merge);
        Sorting.insertionSort(insertion);
        assertArrayEquals(verwacht, merge);
        assertArrayEquals(verwacht, insertion);
    }

    @Test
    void toonStappenGeeftZelfdeUitkomst() {
        Integer[] a = {5, 2, 4, 1, 3};
        Integer[] b = a.clone();
        Sorting.mergeSort(a);
        Sorting.mergeSort(b, true);
        assertArrayEquals(a, b);
    }
}
