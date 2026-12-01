package nl.han.adp.search;

import nl.han.adp.lists.MyList;

// verwacht gesorteerde data, geeft -1 als key er niet in zit
public final class BinarySearch {

    private BinarySearch() {
    }

    public static <T extends Comparable<T>> int search(T[] array, T key) {
        return search(array, key, false);
    }

    public static <T extends Comparable<T>> int search(T[] array, T key, boolean toonStappen) {
        int low = 0;
        int high = array.length - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (toonStappen) {
                System.out.println("  low=" + low + " mid=" + mid + " high=" + high + " -> " + array[mid]);
            }

            int vergelijking = array[mid].compareTo(key);
            if (vergelijking == 0) {
                return mid;
            } else if (vergelijking < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static <T extends Comparable<T>> int search(MyList<T> list, T key) {
        int low = 0;
        int high = list.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int vergelijking = list.get(mid).compareTo(key);
            if (vergelijking == 0) {
                return mid;
            } else if (vergelijking < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static <T> int linearSearch(T[] array, T key) {
        for (int i = 0; i < array.length; i++) {
            if (array[i].equals(key)) {
                return i;
            }
        }
        return -1;
    }
}
