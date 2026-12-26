import java.util.*;

// Section 3.16: a trie (prefix tree) for search as you type
public class Trie {

    private static class Node {
        final Map<Character, Node> children = new TreeMap<>();   // sorted: suggestions come out alphabetically
        final Set<String> titles = new TreeSet<>();               // titles whose word ends here
    }

    private final Node root = new Node();

    void add(String title) {
        for (String word : title.toLowerCase().split("[^\\p{L}\\p{N}]+")) {
            if (word.isEmpty()) continue;
            Node n = root;
            for (char c : word.toCharArray()) n = n.children.computeIfAbsent(c, k -> new Node());
            n.titles.add(title);
        }
    }

    /** Walk the prefix (O(length of prefix)), then collect everything below it. */
    List<String> suggest(String prefix, int limit) {
        Node n = root;
        for (char c : prefix.toLowerCase().toCharArray()) {
            n = n.children.get(c);
            if (n == null) return List.of();
        }
        Set<String> out = new LinkedHashSet<>();
        collect(n, out, limit);
        return new ArrayList<>(out);
    }

    private void collect(Node n, Set<String> out, int limit) {
        if (out.size() >= limit) return;
        for (String t : n.titles) { if (out.size() < limit) out.add(t); }
        for (Node child : n.children.values()) collect(child, out, limit);
    }

    public static void main(String[] args) {
        Trie t = new Trie();
        for (String title : List.of("Java from Zero", "JavaScript Basics", "SQL & Databases", "Spring Boot: REST APIs",
                                    "React for Java Developers", "Docker Basics")) t.add(title);
        for (String p : List.of("j", "jav", "javas", "sp", "ba", "x")) System.out.println(p + " -> " + t.suggest(p, 5));
    }
}
