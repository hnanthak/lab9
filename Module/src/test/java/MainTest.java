import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    public void insertionSortTest() {
        assertArrayEquals(new int[]{1, 2, 3},
                Main.insertionSort(new int[]{3, 1, 2}));

        assertArrayEquals(new int[]{1, 2, 3},
                Main.insertionSort(new int[]{1, 2, 3}));

        assertArrayEquals(new int[]{5},
                Main.insertionSort(new int[]{5}));
    }

    @Test
    public void mergeTest() {
        int[] arr1 = new int[4];
        Main.merge(new int[]{1, 3}, new int[]{2, 4}, arr1);
        assertArrayEquals(new int[]{1, 2, 3, 4}, arr1);

        int[] arr2 = new int[3];
        Main.merge(new int[]{1}, new int[]{2, 3}, arr2);
        assertArrayEquals(new int[]{1, 2, 3}, arr2);

        int[] arr3 = new int[3];
        Main.merge(new int[]{2, 3}, new int[]{1}, arr3);
        assertArrayEquals(new int[]{1, 2, 3}, arr3);
    }

    @Test
    public void mergeSortTest() {
        int[] arr1 = {4, 2, 1, 3};
        Main.mergeSort(arr1);
        assertArrayEquals(new int[]{1, 2, 3, 4}, arr1);

        int[] arr2 = {5, 3, 1};
        Main.mergeSort(arr2);
        assertArrayEquals(new int[]{1, 3, 5}, arr2);

        int[] arr3 = {7};
        Main.mergeSort(arr3);
        assertArrayEquals(new int[]{7}, arr3);
    }

}
