import java.util.Arrays;

// Section 3.9: selection sort - find the minimum of the unsorted part, swap it into place
public class SelectionSort {

    static void selectionSort(int[] a) {
        long comparisons = 0, swaps = 0;
        for (int k = 0; k < a.length - 1; k++) {
            int min = k;
            for (int j = k + 1; j < a.length; j++) {
                comparisons++;
                if (a[j] < a[min]) min = j;
            }
            if (min != k) { int t = a[k]; a[k] = a[min]; a[min] = t; swaps++; }
            System.out.println("pass " + (k + 1) + ": " + Arrays.toString(a));
        }
        System.out.println("comparisons = " + comparisons + ", swaps = " + swaps);
    }

    public static void main(String[] args) {
        selectionSort(new int[] {64, 25, 12, 22, 11});
        int[] sorted = {1, 2, 3, 4, 5};
        System.out.println("already sorted:");
        selectionSort(sorted);
    }
}
