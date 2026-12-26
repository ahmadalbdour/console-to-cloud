import java.util.Arrays;

// Section 3.9 - Sorting
public class L34_Sorting {

    static void insertionSort(int[] a) {                   // O(n^2), O(n) if nearly sorted
        for (int i = 1; i < a.length; i++) {
            int key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > key) {
                a[j + 1] = a[j];                           // shift bigger values right
                j--;
            }
            a[j + 1] = key;
        }
    }

    static void mergeSort(int[] a) {                       // O(n log n), stable
        if (a.length < 2) return;
        int mid = a.length / 2;
        int[] left = Arrays.copyOfRange(a, 0, mid);
        int[] right = Arrays.copyOfRange(a, mid, a.length);
        mergeSort(left);
        mergeSort(right);
        merge(left, right, a);
    }

    static void merge(int[] left, int[] right, int[] out) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            out[k++] = (left[i] <= right[j]) ? left[i++] : right[j++];
        }
        while (i < left.length) out[k++] = left[i++];
        while (j < right.length) out[k++] = right[j++];
    }

    static void quickSort(int[] a, int lo, int hi) {       // O(n log n) average, in place
        if (lo >= hi) return;
        int p = partition(a, lo, hi);
        quickSort(a, lo, p - 1);
        quickSort(a, p + 1, hi);
    }

    static int partition(int[] a, int lo, int hi) {        // Lomuto: last element is pivot
        int pivot = a[hi];
        int i = lo;                                        // next place for a small value
        for (int j = lo; j < hi; j++) {
            if (a[j] < pivot) swap(a, i++, j);
        }
        swap(a, i, hi);                                    // pivot to its final place
        return i;
    }

    static void swap(int[] a, int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }

    public static void main(String[] args) {
        int[] a = {60, 80, 50, 70, 40};
        int[] b = a.clone(), c = a.clone();
        insertionSort(a);
        mergeSort(b);
        quickSort(c, 0, c.length - 1);
        System.out.println(Arrays.toString(a) + Arrays.toString(b) + Arrays.toString(c));

        java.util.Random r = new java.util.Random(1);
        int[] big = r.ints(200_000, 0, 1_000_000).toArray();
        int[] x = big.clone(), y = big.clone(), z = big.clone();
        long t0 = System.nanoTime(); mergeSort(x);
        long t1 = System.nanoTime(); Arrays.sort(y);
        long t2 = System.nanoTime(); insertionSort(Arrays.copyOf(z, 20_000));
        long t3 = System.nanoTime();
        System.out.printf("merge 200k: %d ms, Arrays.sort 200k: %d ms, insertion 20k: %d ms, equal=%b%n",
                (t1 - t0) / 1_000_000, (t2 - t1) / 1_000_000, (t3 - t2) / 1_000_000, Arrays.equals(x, y));
    }
}
