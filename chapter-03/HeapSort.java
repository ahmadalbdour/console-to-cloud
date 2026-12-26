import java.util.Arrays;

// Section 3.14: max-heap in an array (0-based), heapify, build-heap and heapsort, as traced in the book
public class HeapSort {

    static void heapify(int[] a, int size, int i) {               // O(log n): float the value down
        int largest = i, l = 2 * i + 1, r = 2 * i + 2;
        if (l < size && a[l] > a[largest]) largest = l;
        if (r < size && a[r] > a[largest]) largest = r;
        if (largest != i) {
            int t = a[i]; a[i] = a[largest]; a[largest] = t;
            heapify(a, size, largest);
        }
    }

    static void buildHeap(int[] a, boolean trace) {                              // O(n)
        for (int i = a.length / 2 - 1; i >= 0; i--) {
            heapify(a, a.length, i);
            if (trace) System.out.println("  heapify(" + (i + 1) + "): " + Arrays.toString(a));   // 1-based like the book
        }
    }

    static void heapSort(int[] a) {                               // O(n log n), in place
        buildHeap(a, false);
        for (int end = a.length - 1; end > 0; end--) {
            int t = a[0]; a[0] = a[end]; a[end] = t;               // the max goes to its final place
            heapify(a, end, 0);
        }
    }

    static int[] insert(int[] heap, int value) {                  // sift up
        int[] a = Arrays.copyOf(heap, heap.length + 1);
        int i = a.length - 1;
        a[i] = value;
        while (i > 0 && a[(i - 1) / 2] < a[i]) {
            int p = (i - 1) / 2; int t = a[p]; a[p] = a[i]; a[i] = t; i = p;
            System.out.println("  swap up: " + Arrays.toString(a));
        }
        return a;
    }

    public static void main(String[] args) {
        int[] h = {16, 4, 10, 14, 7, 9, 3, 2, 8, 1};
        heapify(h, h.length, 1);
        System.out.println("Heapify(A, 2): " + Arrays.toString(h));
        int[] a = {4, 1, 3, 2, 16, 9, 10, 14, 8, 7};
        System.out.println("BuildHeap " + Arrays.toString(a));
        buildHeap(a, true);
        int[] s = {16, 14, 10, 8, 7, 9, 3, 2, 4, 1};
        heapSort(s);
        System.out.println("HeapSort: " + Arrays.toString(s));
        System.out.println("insert 60 into [50, 30, 20, 15, 10, 8, 16]");
        System.out.println("result: " + Arrays.toString(insert(new int[] {50, 30, 20, 15, 10, 8, 16}, 60)));
    }
}
