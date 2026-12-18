package nl.han.adp.sort;

import java.util.Arrays;

public final class Sorting {

    private Sorting() {
    }

    public static <T extends Comparable<T>> void mergeSort(T[] array) {
        mergeSort(array, false);
    }

    public static <T extends Comparable<T>> void mergeSort(T[] array, boolean toonStappen) {
        if (array.length < 2) {
            return;
        }
        // een hulparray voor alle merges, anders maakt elke merge een nieuwe aan
        T[] hulp = Arrays.copyOf(array, array.length);
        mergeSort(array, hulp, 0, array.length - 1, toonStappen);
    }

    private static <T extends Comparable<T>> void mergeSort(T[] array, T[] hulp, int low, int high, boolean toonStappen) {
        if (low >= high) {
            return;
        }
        int mid = low + (high - low) / 2;
        mergeSort(array, hulp, low, mid, toonStappen);
        mergeSort(array, hulp, mid + 1, high, toonStappen);
        merge(array, hulp, low, mid, high);
        if (toonStappen) {
            System.out.println("  merge [" + low + ".." + high + "] -> " + Arrays.toString(Arrays.copyOfRange(array, low, high + 1)));
        }
    }

    private static <T extends Comparable<T>> void merge(T[] array, T[] hulp, int low, int mid, int high) {
        System.arraycopy(array, low, hulp, low, high - low + 1);
        int links = low;
        int rechts = mid + 1;
        for (int i = low; i <= high; i++) {
            // <= houdt gelijke elementen in originele volgorde (stabiel)
            if (rechts > high || (links <= mid && hulp[links].compareTo(hulp[rechts]) <= 0)) {
                array[i] = hulp[links++];
            } else {
                array[i] = hulp[rechts++];
            }
        }
    }

    public static <T extends Comparable<T>> void insertionSort(T[] array) {
        for (int i = 1; i < array.length; i++) {
            T huidig = array[i];
            int j = i - 1;
            while (j >= 0 && array[j].compareTo(huidig) > 0) {
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = huidig;
        }
    }
}
