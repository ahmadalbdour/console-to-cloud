import java.util.Arrays;

// Section 3.11: open addressing with linear probing (the other way to handle collisions)
public class LinearProbingMap {

    private final String[] keys;
    private final int[] values;
    private int size;

    LinearProbingMap(int capacity) { keys = new String[capacity]; values = new int[capacity]; }

    int indexOf(String key) { return Math.floorMod(key.hashCode(), keys.length); }      // compression: hash mod m

    void put(String key, int value) {
        if (size == keys.length - 1) throw new IllegalStateException("table full: resize first");
        int i = indexOf(key);
        StringBuilder path = new StringBuilder(String.valueOf(i));
        while (keys[i] != null && !keys[i].equals(key)) {
            i = (i + 1) % keys.length;                   // collision: try the next slot
            path.append(" -> ").append(i);
        }
        if (keys[i] == null) size++;
        keys[i] = key; values[i] = value;
        System.out.printf("put %-6s home %d, probes %s%n", key, indexOf(key), path);
    }

    Integer get(String key) {
        int i = indexOf(key);
        while (keys[i] != null) {
            if (keys[i].equals(key)) return values[i];
            i = (i + 1) % keys.length;
        }
        return null;                                     // an empty slot ends the search
    }

    public static void main(String[] args) {
        LinearProbingMap m = new LinearProbingMap(7);
        String[] words = {"java", "sql", "spring", "react", "docker", "git"};
        for (int k = 0; k < words.length; k++) m.put(words[k], k + 1);
        System.out.println(Arrays.toString(m.keys));
        System.out.println("get(react) = " + m.get("react") + ", get(aws) = " + m.get("aws"));
    }
}
