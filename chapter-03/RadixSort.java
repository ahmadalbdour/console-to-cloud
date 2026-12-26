import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

// Section 3.7: a queue application - LSD radix sort with 10 bucket queues
public class RadixSort {

    static void radixSort(int[] a) {
        @SuppressWarnings("unchecked")
        Queue<Integer>[] buckets = new Queue[10];
        for (int d = 0; d < 10; d++) buckets[d] = new ArrayDeque<>();
        int max = Arrays.stream(a).max().orElse(0);
        for (int place = 1; max / place > 0; place *= 10) {
            for (int x : a) buckets[(x / place) % 10].add(x);          // enqueue by the current digit
            int i = 0;
            for (Queue<Integer> q : buckets) while (!q.isEmpty()) a[i++] = q.remove();   // dequeue in order
            System.out.println("by " + (place == 1 ? "ones    " : place == 10 ? "tens    " : "hundreds") + ": " + Arrays.toString(a));
        }
    }

    public static void main(String[] args) {
        int[] a = {170, 45, 75, 90, 802, 24, 2, 66};
        System.out.println("start      : " + Arrays.toString(a));
        radixSort(a);
    }
}
