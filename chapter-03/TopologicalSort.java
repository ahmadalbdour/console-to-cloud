import java.util.*;

// Section 3.15: learning order from prerequisites (topological sort with DFS) and cycle detection
public class TopologicalSort {

    static Map<String, List<String>> requires = new LinkedHashMap<>();   // course -> courses it requires

    static void require(String course, String... first) {
        requires.computeIfAbsent(course, k -> new ArrayList<>()).addAll(List.of(first));
        for (String f : first) requires.computeIfAbsent(f, k -> new ArrayList<>());
    }

    /** DFS: visit everything a course requires, then add the course itself. */
    static List<String> learningOrder(String goal) {
        List<String> order = new ArrayList<>();
        visit(goal, new HashSet<>(), new HashSet<>(), order);
        return order;
    }

    static void visit(String c, Set<String> done, Set<String> inProgress, List<String> order) {
        if (done.contains(c)) return;
        if (!inProgress.add(c)) throw new IllegalStateException("cycle at " + c);
        for (String r : requires.get(c)) visit(r, done, inProgress, order);
        inProgress.remove(c);
        done.add(c);
        order.add(c);                                       // after its prerequisites
    }

    static boolean reachable(String from, String to) {     // is there a path from -> ... -> to ?
        Deque<String> stack = new ArrayDeque<>(List.of(from));
        Set<String> seen = new HashSet<>();
        while (!stack.isEmpty()) {
            String c = stack.pop();
            if (c.equals(to)) return true;
            if (seen.add(c)) requires.get(c).forEach(stack::push);
        }
        return false;
    }

    public static void main(String[] args) {
        require("Java", "Programming Basics");
        require("SQL", "Programming Basics");
        require("Spring Boot", "Java", "SQL");
        require("React", "JavaScript");
        require("Full Stack Project", "Spring Boot", "React");
        System.out.println("order for Full Stack Project: " + learningOrder("Full Stack Project"));
        System.out.println("would 'Java requires Spring Boot' make a cycle? " + reachable("Spring Boot", "Java"));
        require("Java", "Spring Boot");                     // add the bad edge anyway
        try { learningOrder("Full Stack Project"); } catch (IllegalStateException e) { System.out.println("error: " + e.getMessage()); }
    }
}
