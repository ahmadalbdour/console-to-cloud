// Section 3.1 - Measuring efficiency: same problem, two algorithms
public class L31_BigO {

    // O(n): one addition per number
    static long sumLoop(long n) {
        long sum = 0;
        for (long i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }

    // O(1): one formula, whatever n is
    static long sumFormula(long n) {
        return n * (n + 1) / 2;
    }

    // O(n^2): compare every pair
    static boolean hasDuplicateSlow(int[] a) {
        for (int i = 0; i < a.length; i++)
            for (int j = i + 1; j < a.length; j++)
                if (a[i] == a[j]) return true;
        return false;
    }

    // O(n): remember what we have seen (Section 3.11)
    static boolean hasDuplicateFast(int[] a) {
        java.util.Set<Integer> seen = new java.util.HashSet<>();
        for (int x : a)
            if (!seen.add(x)) return true;
        return false;
    }

    // linear search: best O(1), worst O(n)
    static int indexOf(int[] a, int key) {
        for (int i = 0; i < a.length; i++)
            if (a[i] == key) return i;
        return -1;
    }

    public static void main(String[] args) {
        for (long n : new long[]{1_000, 1_000_000, 100_000_000}) {
            long t0 = System.nanoTime();
            long a = sumLoop(n);
            long t1 = System.nanoTime();
            long b = sumFormula(n);
            long t2 = System.nanoTime();
            System.out.printf("n=%,d loop=%,d us formula=%,d us same=%b%n",
                    n, (t1 - t0) / 1000, (t2 - t1) / 1000, a == b);
        }
        int[] data = {60, 80, 50, 70, 40, 80};
        System.out.println(hasDuplicateSlow(data) + " " + hasDuplicateFast(data));
        System.out.println(indexOf(data, 60) + " " + indexOf(data, 99));
    }
}
