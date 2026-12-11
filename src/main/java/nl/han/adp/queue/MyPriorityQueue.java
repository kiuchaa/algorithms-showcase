package nl.han.adp.queue;

import java.util.NoSuchElementException;

// binary min-heap in een array: kind van i zit op 2i+1 en 2i+2, ouder op (i-1)/2
public class MyPriorityQueue<T extends Comparable<T>> {

    private static final int DEFAULT_CAPACITY = 10;

    private Object[] heap = new Object[DEFAULT_CAPACITY];
    private int size;

    public void add(T value) {
        if (value == null) {
            throw new IllegalArgumentException("null heeft geen prioriteit");
        }
        if (size == heap.length) {
            Object[] groter = new Object[heap.length * 2];
            System.arraycopy(heap, 0, groter, 0, size);
            heap = groter;
        }
        heap[size] = value;
        siftUp(size++);
    }

    public T peek() {
        if (size == 0) {
            throw new NoSuchElementException("Queue is leeg");
        }
        return get(0);
    }

    public T poll() {
        T min = peek();
        heap[0] = heap[--size];
        heap[size] = null;
        if (size > 0) {
            siftDown(0);
        }
        return min;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void siftUp(int i) {
        while (i > 0) {
            int ouder = (i - 1) / 2;
            if (get(i).compareTo(get(ouder)) >= 0) {
                return;
            }
            swap(i, ouder);
            i = ouder;
        }
    }

    private void siftDown(int i) {
        while (true) {
            int kleinste = i;
            int links = 2 * i + 1;
            int rechts = links + 1;
            if (links < size && get(links).compareTo(get(kleinste)) < 0) {
                kleinste = links;
            }
            if (rechts < size && get(rechts).compareTo(get(kleinste)) < 0) {
                kleinste = rechts;
            }
            if (kleinste == i) {
                return;
            }
            swap(i, kleinste);
            i = kleinste;
        }
    }

    @SuppressWarnings("unchecked")
    private T get(int i) {
        return (T) heap[i];
    }

    private void swap(int a, int b) {
        Object tmp = heap[a];
        heap[a] = heap[b];
        heap[b] = tmp;
    }

    // de heap-array zelf, dus niet gesorteerd
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) sb.append(", ");
            sb.append(heap[i]);
        }
        return sb.append("]").toString();
    }
}
