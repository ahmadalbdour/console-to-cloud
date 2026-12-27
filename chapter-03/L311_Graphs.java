import java.util.*;

// Section 3.15 - Graphs: adjacency list, BFS, DFS, grid islands
public class L311_Graphs {

    static Map<String, List<String>> graph = new HashMap<>();

    static void addEdge(String a, String b) {                // undirected
        graph.computeIfAbsent(a, k -> new ArrayList<>()).add(b);
        graph.computeIfAbsent(b, k -> new ArrayList<>()).add(a);
    }

    // BFS: fewest edges from start to goal  O(V + E)
    static List<String> shortestPath(String start, String goal) {
        Map<String, String> parent = new HashMap<>();
        Queue<String> queue = new ArrayDeque<>();
        queue.offer(start);
        parent.put(start, null);
        while (!queue.isEmpty()) {
            String city = queue.poll();
            if (city.equals(goal)) break;
            for (String next : graph.getOrDefault(city, List.of())) {
                if (!parent.containsKey(next)) {             // not visited yet
                    parent.put(next, city);
                    queue.offer(next);
                }
            }
        }
        if (!parent.containsKey(goal)) return List.of();
        LinkedList<String> path = new LinkedList<>();
        for (String c = goal; c != null; c = parent.get(c)) path.addFirst(c);
        return path;
    }

    // DFS: visit everything reachable  O(V + E)
    static void dfs(String city, Set<String> visited, List<String> order) {
        if (!visited.add(city)) return;
        order.add(city);
        for (String next : graph.getOrDefault(city, List.of())) dfs(next, visited, order);
    }

    // grid as a graph: count islands of '1'
    static int countIslands(char[][] grid) {
        int count = 0;
        for (int r = 0; r < grid.length; r++)
            for (int c = 0; c < grid[0].length; c++)
                if (grid[r][c] == '1') { count++; sink(grid, r, c); }
        return count;
    }
    static void sink(char[][] g, int r, int c) {
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != '1') return;
        g[r][c] = '0';                                       // mark visited
        sink(g, r + 1, c); sink(g, r - 1, c); sink(g, r, c + 1); sink(g, r, c - 1);
    }

    public static void main(String[] args) {
        addEdge("Derby", "Lincoln"); addEdge("Derby", "Stoke"); addEdge("Derby", "Oxford");
        addEdge("Lincoln", "York"); addEdge("Stoke", "Leeds"); addEdge("York", "Leeds");
        addEdge("Oxford", "Newbury"); addEdge("Newbury", "Brighton");
        System.out.println(shortestPath("Derby", "Leeds"));
        System.out.println(shortestPath("Lincoln", "Brighton"));
        List<String> order = new ArrayList<>();
        dfs("Derby", new HashSet<>(), order);
        System.out.println(order);
        char[][] grid = {
                "11000".toCharArray(),
                "11000".toCharArray(),
                "00100".toCharArray(),
                "00011".toCharArray()};
        System.out.println(countIslands(grid));
    }
}
