package nl.han.adp.queue;

import java.util.NoSuchElementException;

// priority queue als gesorteerde array: van groot naar klein, dus het minimum staat achteraan
// toevoegen is een stap van insertion sort, verwijderMinimum pakt gewoon het laatste element
// bij gelijke prioriteit gaat het eerst toegevoegde element voor
public class MyPriorityQueue<T extends Comparable<T>> {

    private static final int DEFAULT_CAPACITY = 10;

    private Object[] data = new Object[DEFAULT_CAPACITY];
    private int size;

    public void toevoegen(T value) {
        if (value == null) {
            throw new IllegalArgumentException("null mag niet");
        }
        if (size == data.length) {
            Object[] groter = new Object[data.length * 2];
            System.arraycopy(data, 0, groter, 0, size);
            data = groter;
        }
        // gelijke waarden schuiven ook op, zo blijft het eerst toegevoegde element achteraan (FIFO)
        int j = size - 1;
        while (j >= 0 && get(j).compareTo(value) <= 0) {
            data[j + 1] = data[j];
            j--;
        }
        data[j + 1] = value;
        size++;
    }

    // O(1): het minimum staat altijd achteraan
    public T bekijkMinimum() {
        if (size == 0) {
            throw new NoSuchElementException("Queue is leeg");
        }
        return get(size - 1);
    }

    // O(1): laatste element eraf, er hoeft niks te schuiven
    public T verwijderMinimum() {
        T min = bekijkMinimum();
        size--;
        data[size] = null;
        return min;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @SuppressWarnings("unchecked")
    private T get(int i) {
        return (T) data[i];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) sb.append(", ");
            sb.append(data[i]);
        }
        return sb.append("]").toString();
    }
}
