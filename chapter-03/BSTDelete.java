import java.util.ArrayList;
import java.util.List;

// Section 3.13: deleting from a BST - the three cases - and the inorder successor
public class BSTDelete {

    static class Node { int key; Node left, right; Node(int k) { key = k; } }

    static Node insert(Node n, int k) {
        if (n == null) return new Node(k);
        if (k < n.key) n.left = insert(n.left, k); else if (k > n.key) n.right = insert(n.right, k);
        return n;
    }

    static Node min(Node n) { while (n.left != null) n = n.left; return n; }

    static Node delete(Node n, int k) {
        if (n == null) return null;
        if (k < n.key) { n.left = delete(n.left, k); return n; }
        if (k > n.key) { n.right = delete(n.right, k); return n; }
        if (n.left == null) return n.right;              // case 1 (leaf) and case 2 (one child)
        if (n.right == null) return n.left;
        Node succ = min(n.right);                        // case 3: two children -> inorder successor
        n.key = succ.key;
        n.right = delete(n.right, succ.key);
        return n;
    }

    static void inorder(Node n, List<Integer> out) { if (n == null) return; inorder(n.left, out); out.add(n.key); inorder(n.right, out); }
    static String show(Node r) { List<Integer> l = new ArrayList<>(); inorder(r, l); return l + "  root=" + (r == null ? "-" : r.key); }

    public static void main(String[] args) {
        Node root = null;
        for (int k : new int[] {50, 30, 70, 20, 40, 60, 80, 65}) root = insert(root, k);
        System.out.println("start          " + show(root));
        root = delete(root, 20); System.out.println("delete 20 leaf " + show(root));
        root = delete(root, 60); System.out.println("delete 60 one  " + show(root));
        root = delete(root, 50); System.out.println("delete 50 two  " + show(root));
    }
}
