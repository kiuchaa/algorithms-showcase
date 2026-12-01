package nl.han.adp.lists;

public interface MyList<T> extends Iterable<T> {

    void add(T value);

    void add(int index, T value);

    T get(int index);

    T set(int index, T value);

    T remove(int index);

    int indexOf(T value);

    default boolean contains(T value) {
        return indexOf(value) != -1;
    }

    int size();

    default boolean isEmpty() {
        return size() == 0;
    }

    void clear();
}
