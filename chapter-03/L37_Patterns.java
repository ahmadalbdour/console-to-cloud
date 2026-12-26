import java.util.*;

// Section 3.12 - Two pointers and sliding window
public class L37_Patterns {

    // sorted array: is there a pair with this sum?  O(n)
    static int[] pairWithSum(int[] sorted, int target) {
        int left = 0, right = sorted.length - 1;
        while (left < right) {
            int sum = sorted[left] + sorted[right];
            if (sum == target) return new int[]{left, right};
            if (sum < target) left++;      // need a bigger sum
            else right--;                  // need a smaller sum
        }
        return new int[0];
    }

    // sorted array: remove duplicates in place, return new length  O(n)
    static int removeDuplicates(int[] a) {
        if (a.length == 0) return 0;
        int write = 1;
        for (int read = 1; read < a.length; read++) {
            if (a[read] != a[write - 1]) a[write++] = a[read];
        }
        return write;
    }

    // fixed window: max sum of k consecutive values  O(n)
    static int maxSumOfK(int[] a, int k) {
        int window = 0;
        for (int i = 0; i < k; i++) window += a[i];
        int best = window;
        for (int i = k; i < a.length; i++) {
            window += a[i] - a[i - k];     // add the new, drop the old
            best = Math.max(best, window);
        }
        return best;
    }

    // variable window: longest substring without repeating characters  O(n)
    static int longestUnique(String s) {
        Set<Character> inWindow = new HashSet<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            while (inWindow.contains(s.charAt(right))) {
                inWindow.remove(s.charAt(left++));   // shrink from the left
            }
            inWindow.add(s.charAt(right));
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(pairWithSum(new int[]{1, 3, 4, 6, 8, 11}, 10)));
        int[] d = {1, 1, 2, 3, 3, 3, 4};
        int n = removeDuplicates(d);
        System.out.println(n + " " + Arrays.toString(Arrays.copyOf(d, n)));
        System.out.println(maxSumOfK(new int[]{2, 1, 5, 1, 3, 2}, 3));
        System.out.println(longestUnique("abcabcbb") + " " + longestUnique("pwwkew"));
    }
}
