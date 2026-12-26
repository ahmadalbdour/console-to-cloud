import java.util.*;

// Section 3.17 - Dynamic programming
public class L312_DP {

    // top-down: recursion + memo  O(n)
    static long fibMemo(int n, long[] memo) {
        if (n <= 1) return n;
        if (memo[n] != 0) return memo[n];
        return memo[n] = fibMemo(n - 1, memo) + fibMemo(n - 2, memo);
    }

    // bottom-up: fill a table  O(n) time, O(1) space
    static long fibTable(int n) {
        if (n <= 1) return n;
        long prev = 0, cur = 1;
        for (int i = 2; i <= n; i++) {
            long next = prev + cur;
            prev = cur;
            cur = next;
        }
        return cur;
    }

    // ways to climb n stairs taking 1 or 2 steps
    static long climbStairs(int n) {
        long[] ways = new long[n + 1];
        ways[0] = 1;
        for (int i = 1; i <= n; i++) {
            ways[i] = ways[i - 1] + (i >= 2 ? ways[i - 2] : 0);
        }
        return ways[n];
    }

    // fewest coins to make amount, or -1
    static int minCoins(int[] coins, int amount) {
        int[] best = new int[amount + 1];
        Arrays.fill(best, Integer.MAX_VALUE);
        best[0] = 0;
        for (int a = 1; a <= amount; a++) {
            for (int c : coins) {
                if (c <= a && best[a - c] != Integer.MAX_VALUE) {
                    best[a] = Math.min(best[a], best[a - c] + 1);
                }
            }
        }
        return best[amount] == Integer.MAX_VALUE ? -1 : best[amount];
    }

    // 0/1 knapsack: best value within capacity
    static int knapsack(int[] weight, int[] value, int capacity) {
        int[] best = new int[capacity + 1];
        for (int i = 0; i < weight.length; i++) {
            for (int c = capacity; c >= weight[i]; c--) {     // backwards: each item once
                best[c] = Math.max(best[c], best[c - weight[i]] + value[i]);
            }
        }
        return best[capacity];
    }

    public static void main(String[] args) {
        System.out.println(fibMemo(50, new long[51]) + " " + fibTable(50));
        System.out.println(climbStairs(4) + " " + climbStairs(10));
        System.out.println(minCoins(new int[]{1, 5, 10, 25}, 63) + " " + minCoins(new int[]{1, 3, 4}, 6)
                + " " + minCoins(new int[]{2}, 3));
        System.out.println(knapsack(new int[]{1, 3, 4, 5}, new int[]{1, 4, 5, 7}, 7));
    }
}
