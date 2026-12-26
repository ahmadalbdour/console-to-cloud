// Section 3.8 - Recursion
public class L33_Recursion {

    static long factorial(int n) {
        if (n <= 1) return 1;                 // base case
        return n * factorial(n - 1);          // smaller problem
    }

    static int sum(int[] a, int i) {          // sum of a[i..end]
        if (i == a.length) return 0;
        return a[i] + sum(a, i + 1);
    }

    static long power(long x, int n) {        // O(log n): halve n each time
        if (n == 0) return 1;
        long half = power(x, n / 2);
        return (n % 2 == 0) ? half * half : half * half * x;
    }

    static String reverse(String s) {
        if (s.length() <= 1) return s;
        return reverse(s.substring(1)) + s.charAt(0);
    }

    static long calls = 0;
    static long fib(int n) {                  // O(2^n): repeats work (fixed in 3.12)
        calls++;
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }

    static void hanoi(int n, char from, char to, char via) {
        if (n == 0) return;
        hanoi(n - 1, from, via, to);
        System.out.println("move disk " + n + " " + from + " -> " + to);
        hanoi(n - 1, via, to, from);
    }

    public static void main(String[] args) {
        System.out.println(factorial(5));
        System.out.println(sum(new int[]{60, 80, 50, 70, 40}, 0));
        System.out.println(power(2, 10));
        System.out.println(reverse("Java"));
        System.out.println(fib(30) + " in " + calls + " calls");
        hanoi(3, 'A', 'C', 'B');
    }
}
