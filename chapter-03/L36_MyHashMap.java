import java.util.*;

// Section 3.11 - A simplified HashMap with chaining, plus hashing patterns
public class L36_MyHashMap {

    static class MyHashMap<K, V> {
        private static class Node<K, V> {
            final K key; V value; Node<K, V> next;
            Node(K key, V value, Node<K, V> next) { this.key = key; this.value = value; this.next = next; }
        }

        @SuppressWarnings("unchecked")
        private Node<K, V>[] buckets = new Node[8];
        private int size = 0;

        private int indexFor(Object key, int length) {
            return (key.hashCode() & 0x7fffffff) % length;     // non-negative bucket number
        }

        public V put(K key, V value) {
            int i = indexFor(key, buckets.length);
            for (Node<K, V> n = buckets[i]; n != null; n = n.next) {
                if (n.key.equals(key)) { V old = n.value; n.value = value; return old; }   // replace
            }
            buckets[i] = new Node<>(key, value, buckets[i]);   // add at the head of the chain
            if (++size > buckets.length * 0.75) resize();
            return null;
        }

        public V get(K key) {
            int i = indexFor(key, buckets.length);
            for (Node<K, V> n = buckets[i]; n != null; n = n.next) {
                if (n.key.equals(key)) return n.value;
            }
            return null;
        }

        public int size() { return size; }

        @SuppressWarnings("unchecked")
        private void resize() {
            Node<K, V>[] old = buckets;
            buckets = new Node[old.length * 2];
            for (Node<K, V> head : old)
                for (Node<K, V> n = head; n != null; n = n.next) {
                    int i = indexFor(n.key, buckets.length);
                    buckets[i] = new Node<>(n.key, n.value, buckets[i]);
                }
        }
    }

    // pattern: Two Sum in O(n)
    static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();          // value -> index
        for (int i = 0; i < nums.length; i++) {
            Integer j = seen.get(target - nums[i]);
            if (j != null) return new int[]{j, i};
            seen.put(nums[i], i);
        }
        return new int[0];
    }

    // pattern: group anagrams
    static Collection<List<String>> groupAnagrams(String[] words) {
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String w : words) {
            char[] c = w.toCharArray();
            Arrays.sort(c);
            groups.computeIfAbsent(new String(c), k -> new ArrayList<>()).add(w);
        }
        return groups.values();
    }

    public static void main(String[] args) {
        MyHashMap<String, Integer> ages = new MyHashMap<>();
        String[] names = {"Sara", "Oliver", "Leah", "Alex", "Joan", "Will", "Mark"};
        for (int k = 0; k < names.length; k++) ages.put(names[k], 25 + k);
        ages.put("Sara", 30);
        System.out.println(ages.get("Sara") + " " + ages.get("Mark") + " " + ages.get("Nobody") + " size=" + ages.size());
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));
        System.out.println(Arrays.toString(twoSum(new int[]{3, 2, 4}, 6)));
        System.out.println(groupAnagrams(new String[]{"eat", "tea", "tan", "ate", "nat", "bat"}));
    }
}
