// Section 3.10 - Binary search and its variants
public class L35_BinarySearch {

    static int binarySearch(int[] a, int target) {         // O(log n)
        int low = 0, high = a.length - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;              // no int overflow
            if (a[mid] == target) return mid;
            if (a[mid] < target) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    static int firstIndexOf(int[] a, int target) {         // first occurrence
        int low = 0, high = a.length - 1, answer = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (a[mid] >= target) {
                if (a[mid] == target) answer = mid;        // remember, keep looking left
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return answer;
    }

    static int sqrtFloor(int x) {                          // binary search on the answer
        long low = 0, high = x;
        while (low < high) {
            long mid = (low + high + 1) / 2;
            if (mid * mid <= x) low = mid;
            else high = mid - 1;
        }
        return (int) low;
    }

    public static void main(String[] args) {
        int[] marks = {40, 50, 60, 70, 80};
        System.out.println(binarySearch(marks, 70) + " " + binarySearch(marks, 65));
        int[] dup = {10, 20, 20, 20, 30};
        System.out.println(firstIndexOf(dup, 20) + " " + firstIndexOf(dup, 25));
        System.out.println(sqrtFloor(50) + " " + sqrtFloor(81) + " " + sqrtFloor(2_000_000_000));
    }
}
