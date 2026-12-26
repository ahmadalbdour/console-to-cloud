import java.util.NoSuchElementException;

// Section 3.5: doubly linked list and circular singly linked list, every operation by hand
public class LinkedListVariants {

    static class DoublyLinkedList<T> {
        private static class Node<T> { T value; Node<T> prev, next; Node(T v) { value = v; } }
        private Node<T> head, tail;
        private int size;

        boolean isEmpty() { return size == 0; }
        void addFirst(T v) {                       // O(1)
            Node<T> n = new Node<>(v);
            if (isEmpty()) { head = tail = n; }
            else { n.next = head; head.prev = n; head = n; }
            size++;
        }
        void addLast(T v) {                        // O(1)
            Node<T> n = new Node<>(v);
            if (isEmpty()) { head = tail = n; }
            else { tail.next = n; n.prev = tail; tail = n; }
            size++;
        }
        T removeFirst() {                          // O(1)
            if (isEmpty()) throw new NoSuchElementException("empty");
            T v = head.value;
            head = head.next;
            if (head == null) tail = null; else head.prev = null;
            size--;
            return v;
        }
        T removeLast() {                           // O(1): thanks to prev, no walk from the head
            if (isEmpty()) throw new NoSuchElementException("empty");
            T v = tail.value;
            tail = tail.prev;
            if (tail == null) head = null; else tail.next = null;
            size--;
            return v;
        }
        void insertAt(int index, T v) {            // O(n): walk to the position
            if (index < 0 || index > size) throw new IndexOutOfBoundsException(index);
            if (index == 0) { addFirst(v); return; }
            if (index == size) { addLast(v); return; }
            Node<T> cur = head;
            for (int i = 0; i < index; i++) cur = cur.next;
            Node<T> n = new Node<>(v);
            n.prev = cur.prev; n.next = cur;
            cur.prev.next = n; cur.prev = n;
            size++;
        }
        T removeAt(int index) {                    // O(n)
            if (index < 0 || index >= size) throw new IndexOutOfBoundsException(index);
            if (index == 0) return removeFirst();
            if (index == size - 1) return removeLast();
            Node<T> cur = head;
            for (int i = 0; i < index; i++) cur = cur.next;
            cur.prev.next = cur.next; cur.next.prev = cur.prev;
            size--;
            return cur.value;
        }
        String forward()  { StringBuilder sb = new StringBuilder("null <- "); for (Node<T> n = head; n != null; n = n.next) sb.append(n.value).append(n.next != null ? " <-> " : ""); return sb.append(" -> null").toString(); }
        String backward() { StringBuilder sb = new StringBuilder(); for (Node<T> n = tail; n != null; n = n.prev) sb.append(n.value).append(n.prev != null ? " , " : ""); return sb.toString(); }
    }

    /** Circular: the last node points back to the first. We keep only a pointer to the LAST node. */
    static class CircularList<T> {
        private static class Node<T> { T value; Node<T> next; Node(T v) { value = v; } }
        private Node<T> last;
        private int size;

        void addFirst(T v) {
            Node<T> n = new Node<>(v);
            if (last == null) { last = n; n.next = n; }        // one node points to itself
            else { n.next = last.next; last.next = n; }
            size++;
        }
        void addLast(T v) { addFirst(v); last = last.next; }  // add at the front, then move "last" one step
        T removeFirst() {
            if (last == null) throw new NoSuchElementException("empty");
            Node<T> first = last.next;
            if (first == last) last = null; else last.next = first.next;
            size--;
            return first.value;
        }
        /** Round robin: who is next, again and again (players, CPU time slices). */
        String rounds(int steps) {
            StringBuilder sb = new StringBuilder();
            Node<T> n = last.next;
            for (int i = 0; i < steps; i++) { sb.append(n.value).append(i < steps - 1 ? " -> " : ""); n = n.next; }
            return sb.toString();
        }
    }

    public static void main(String[] args) {
        DoublyLinkedList<String> lessons = new DoublyLinkedList<>();
        lessons.addLast("Variables"); lessons.addLast("Loops"); lessons.addFirst("Welcome"); lessons.insertAt(2, "Operators");
        System.out.println(lessons.forward());
        System.out.println("backward: " + lessons.backward());
        System.out.println("removeLast: " + lessons.removeLast() + "   removeAt(1): " + lessons.removeAt(1));
        System.out.println(lessons.forward());

        CircularList<String> turns = new CircularList<>();
        turns.addLast("Sara"); turns.addLast("Oliver"); turns.addLast("Leah");
        System.out.println("turns: " + turns.rounds(7));
        System.out.println("removeFirst: " + turns.removeFirst() + "  -> turns: " + turns.rounds(4));
    }
}
