import java.util.*;

// Section 3.14 - Min-heap on an array, and top-K with PriorityQueue
public class L310_Heap {

    static class MinHeap {
        private int[] a = new int[16];
        private int size = 0;

        void add(int v) {                                   // O(log n)
            if (size == a.length) a = Arrays.copyOf(a, size * 2);
            a[size] = v;
            int i = size++;
            while (i > 0 && a[(i - 1) / 2] > a[i]) {        // sift up
                swap(i, (i - 1) / 2);
                i = (i - 1) / 2;
            }
        }

        int poll() {                                        // O(log n)
            if (size == 0) throw new NoSuchElementException();
            int min = a[0];
            a[0] = a[--size];
            int i = 0;
            while (true) {                                  // sift down
                int l = 2 * i + 1, r = 2 * i + 2, smallest = i;
                if (l < size && a[l] < a[smallest]) smallest = l;
                if (r < size && a[r] < a[smallest]) smallest = r;
                if (smallest == i) break;
                swap(i, smallest);
                i = smallest;
            }
            return min;
        }

        int peek() { return a[0]; }
        int size() { return size; }
        private void swap(int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }
    }

    record RatedCourse(String title, double stars) { }

    // top K rated courses: keep a min-heap of size k  -> O(n log k)
    static List<RatedCourse> topK(List<RatedCourse> all, int k) {
        PriorityQueue<RatedCourse> heap = new PriorityQueue<>(Comparator.comparingDouble(RatedCourse::stars));
        for (RatedCourse c : all) {
            heap.offer(c);
            if (heap.size() > k) heap.poll();               // drop the smallest
        }
        List<RatedCourse> result = new ArrayList<>(heap);
        result.sort(Comparator.comparingDouble(RatedCourse::stars).reversed());
        return result;
    }

    public static void main(String[] args) {
        MinHeap h = new MinHeap();
        for (int v : new int[]{50, 30, 70, 20, 40, 10}) h.add(v);
        StringBuilder sb = new StringBuilder();
        while (h.size() > 0) sb.append(h.poll()).append(' ');
        System.out.println(sb);
        List<RatedCourse> catalog = List.of(new RatedCourse("Java from Zero", 4.6), new RatedCourse("SQL & Databases", 4.8),
                new RatedCourse("Docker Basics", 3.9), new RatedCourse("Spring Boot", 4.7), new RatedCourse("React", 4.2));
        System.out.println(topK(catalog, 3));
    }
}
