// Sections 3.1 and 3.2: count the steps of common loop patterns, then compare with the formula
public class LoopPatterns {

    static long linear(int n)      { long c = 0; for (int i = 0; i < n; i++) c++; return c; }
    static long stepTwo(int n)     { long c = 0; for (int i = 0; i < n; i += 2) c++; return c; }
    static long doubling(int n)    { long c = 0; for (int i = 1; i < n; i *= 2) c++; return c; }
    static long halving(int n)     { long c = 0; for (int i = n; i > 0; i /= 2) c++; return c; }
    static long squareRoot(int n)  { long c = 0; for (int i = 0; (long) i * i < n; i++) c++; return c; }
    static long nested(int n)      { long c = 0; for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) c++; return c; }
    static long triangle(int n)    { long c = 0; for (int i = 0; i < n; i++) for (int j = 0; j < i; j++) c++; return c; }
    static long growingStep(int n) { long c = 0; int p = 0; for (int i = 1; p <= n; i++) { p += i; c++; } return c; }
    static long nLogN(int n)       { long c = 0; for (int i = 0; i < n; i++) for (int j = 1; j < n; j *= 2) c++; return c; }

    /** Algo sum(A, n): counts every primitive step like the book: f(n) = 2n + 3 */
    static long sumSteps(int[] a) {
        long steps = 0;
        int s = 0;          steps++;            // s = 0
        int i = 0;                              // counted with the loop line, like the book
        while (true) {
            steps++;                            // i < n  (checked n + 1 times)
            if (!(i < a.length)) break;
            s = s + a[i];   steps++;            // body   (n times)
            i++;                                // (counted with the test, like the book)
        }
        steps++;                                // return s
        return steps;
    }

    static long gcdSimpleSteps(int x, int y) { long c = 0; int g = Math.min(x, y); while (x % g != 0 || y % g != 0) { g--; c++; } return c + 1; }
    static long gcdEuclidSteps(int x, int y) { long c = 0; while (y != 0) { int t = x % y; x = y; y = t; c++; } return c; }

    public static void main(String[] args) {
        int[] sizes = {16, 1024, 1_000_000};
        System.out.printf("%-26s %12s %12s %16s%n", "pattern", "n=16", "n=1024", "n=1,000,000");
        String[] names = {"i++            O(n)", "i += 2         O(n)", "i *= 2         O(log n)", "i /= 2         O(log n)",
                          "i*i < n        O(sqrt n)", "p += i         O(sqrt n)"};
        java.util.function.IntToLongFunction[] fs = {LoopPatterns::linear, LoopPatterns::stepTwo, LoopPatterns::doubling,
                LoopPatterns::halving, LoopPatterns::squareRoot, LoopPatterns::growingStep};
        for (int k = 0; k < fs.length; k++) {
            System.out.printf("%-26s %,12d %,12d %,16d%n", names[k], fs[k].applyAsLong(16), fs[k].applyAsLong(1024),
                    fs[k].applyAsLong(1_000_000));
        }
        System.out.printf("%-26s %,12d %,12d %16s%n", "nested n x n   O(n^2)", nested(16), nested(1024), "(too slow)");
        System.out.printf("%-26s %,12d %,12d %16s%n", "j < i          O(n^2)", triangle(16), triangle(1024), "(too slow)");
        System.out.printf("%-26s %,12d %,12d %,16d%n", "i, j*=2        O(n log n)", nLogN(16), nLogN(1024), nLogN(1_000_000));
        for (int n : new int[] {5, 10}) {
            System.out.println("sum steps for n=" + n + ": " + sumSteps(new int[n]) + "   formula 2n+3 = " + (2 * n + 3));
        }
        System.out.println("GCD(1071, 462): simple " + gcdSimpleSteps(1071, 462) + " steps, Euclid " + gcdEuclidSteps(1071, 462) + " steps");
    }
}
