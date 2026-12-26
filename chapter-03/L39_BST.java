import java.util.*;

// Section 3.13 - Binary search tree and traversals
public class L39_BST {

    static class Node {
        int key; Node left, right;
        Node(int key) { this.key = key; }
    }

    static Node insert(Node root, int key) {            // O(h)
        if (root == null) return new Node(key);
        if (key < root.key) root.left = insert(root.left, key);
        else if (key > root.key) root.right = insert(root.right, key);
        return root;                                     // duplicates ignored
    }

    static boolean contains(Node root, int key) {       // O(h)
        Node n = root;
        while (n != null) {
            if (key == n.key) return true;
            n = key < n.key ? n.left : n.right;
        }
        return false;
    }

    static void preorder(Node n, List<Integer> out)  { if (n == null) return; out.add(n.key); preorder(n.left, out); preorder(n.right, out); }
    static void inorder(Node n, List<Integer> out)   { if (n == null) return; inorder(n.left, out); out.add(n.key); inorder(n.right, out); }
    static void postorder(Node n, List<Integer> out) { if (n == null) return; postorder(n.left, out); postorder(n.right, out); out.add(n.key); }

    static List<Integer> levelOrder(Node root) {        // BFS with a queue
        List<Integer> out = new ArrayList<>();
        Queue<Node> q = new ArrayDeque<>();
        if (root != null) q.offer(root);
        while (!q.isEmpty()) {
            Node n = q.poll();
            out.add(n.key);
            if (n.left != null) q.offer(n.left);
            if (n.right != null) q.offer(n.right);
        }
        return out;
    }

    static int height(Node n) {
        if (n == null) return 0;
        return 1 + Math.max(height(n.left), height(n.right));
    }

    public static void main(String[] args) {
        Node root = null;
        for (int k : new int[]{50, 30, 70, 20, 40, 60, 80}) root = insert(root, k);
        List<Integer> pre = new ArrayList<>(), in = new ArrayList<>(), post = new ArrayList<>();
        preorder(root, pre); inorder(root, in); postorder(root, post);
        System.out.println("pre  " + pre + "\nin   " + in + "\npost " + post + "\nbfs  " + levelOrder(root));
        System.out.println(contains(root, 60) + " " + contains(root, 65) + " height=" + height(root));

        Node chain = null;
        for (int k = 1; k <= 7; k++) chain = insert(chain, k);   // sorted input -> a "linked list"
        System.out.println("height of sorted insert = " + height(chain));
    }
}
