import java.util.*;

// Sections 3.5 to 3.7 - Linked list, stack and queue built by hand
public class L38_LinkedStackQueue {

    static class MyLinkedList<T> {
        private static class Node<T> {
            T value; Node<T> next;
            Node(T value) { this.value = value; }
        }
        private Node<T> head, tail;
        private int size;

        public void addFirst(T v) {                 // O(1)
            Node<T> n = new Node<>(v);
            n.next = head;
            head = n;
            if (tail == null) tail = n;
            size++;
        }
        public void addLast(T v) {                  // O(1) thanks to tail
            Node<T> n = new Node<>(v);
            if (tail == null) { head = tail = n; }
            else { tail.next = n; tail = n; }
            size++;
        }
        public T removeFirst() {                    // O(1)
            if (head == null) throw new NoSuchElementException();
            T v = head.value;
            head = head.next;
            if (head == null) tail = null;
            size--;
            return v;
        }
        public boolean contains(T v) {              // O(n)
            for (Node<T> n = head; n != null; n = n.next)
                if (n.value.equals(v)) return true;
            return false;
        }
        public int size() { return size; }
        @Override public String toString() {
            StringBuilder sb = new StringBuilder();
            for (Node<T> n = head; n != null; n = n.next) sb.append(n.value).append(n.next != null ? " -> " : "");
            return sb.toString();
        }
    }

    // stack application: balanced brackets  O(n)
    static boolean isBalanced(String exp) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : exp.toCharArray()) {
            switch (c) {
                case '(', '[', '{' -> stack.push(c);
                case ')', ']', '}' -> {
                    if (stack.isEmpty()) return false;
                    char open = stack.pop();
                    if ((c == ')' && open != '(') || (c == ']' && open != '[') || (c == '}' && open != '{'))
                        return false;
                }
                default -> { }
            }
        }
        return stack.isEmpty();
    }

    // queue on a circular array: O(1) offer and poll
    static class ArrayQueue {
        private final int[] data;
        private int head = 0, size = 0;
        ArrayQueue(int capacity) { data = new int[capacity]; }
        boolean offer(int v) {
            if (size == data.length) return false;
            data[(head + size) % data.length] = v;   // tail wraps around
            size++;
            return true;
        }
        int poll() {
            if (size == 0) throw new NoSuchElementException();
            int v = data[head];
            head = (head + 1) % data.length;
            size--;
            return v;
        }
    }

    // queue made of two stacks: amortized O(1)
    static class TwoStackQueue<T> {
        private final Deque<T> in = new ArrayDeque<>(), out = new ArrayDeque<>();
        void offer(T v) { in.push(v); }
        T poll() {
            if (out.isEmpty()) while (!in.isEmpty()) out.push(in.pop());
            return out.pop();
        }
    }

    public static void main(String[] args) {
        MyLinkedList<String> list = new MyLinkedList<>();
        list.addLast("Oliver"); list.addLast("Sara"); list.addFirst("Leah");
        System.out.println(list + " size=" + list.size() + " contains Sara=" + list.contains("Sara"));
        System.out.println("removed " + list.removeFirst() + " -> " + list);
        System.out.println(isBalanced("[()]{}{[()()]()}") + " " + isBalanced("[(])") + " " + isBalanced("(("));
        ArrayQueue q = new ArrayQueue(3);
        q.offer(1); q.offer(2); q.offer(3); q.poll(); q.offer(4);
        System.out.println(q.poll() + " " + q.poll() + " " + q.poll());
        TwoStackQueue<String> tq = new TwoStackQueue<>();
        tq.offer("t1"); tq.offer("t2"); tq.offer("t3");
        System.out.println(tq.poll() + " " + tq.poll());
    }
}
