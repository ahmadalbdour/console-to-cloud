import java.util.Arrays;

// Section 3.4 - A simplified ArrayList: an array that grows
public class L32_MyArrayList {

    static class MyArrayList<T> {
        private Object[] data = new Object[2];   // small on purpose, to see it grow
        private int size = 0;

        public void add(T value) {                // amortized O(1)
            if (size == data.length) grow();
            data[size++] = value;
        }

        public void add(int index, T value) {     // O(n): shift right
            checkIndex(index, size + 1);
            if (size == data.length) grow();
            for (int i = size; i > index; i--) data[i] = data[i - 1];
            data[index] = value;
            size++;
        }

        @SuppressWarnings("unchecked")
        public T get(int index) {                 // O(1)
            checkIndex(index, size);
            return (T) data[index];
        }

        @SuppressWarnings("unchecked")
        public T remove(int index) {              // O(n): shift left
            checkIndex(index, size);
            T old = (T) data[index];
            for (int i = index; i < size - 1; i++) data[i] = data[i + 1];
            data[--size] = null;                  // let the GC free it
            return old;
        }

        public int size() { return size; }

        private void grow() {                     // O(n), but rare
            data = Arrays.copyOf(data, data.length * 2);
            System.out.println("  grow -> capacity " + data.length);
        }

        private void checkIndex(int index, int limit) {
            if (index < 0 || index >= limit)
                throw new IndexOutOfBoundsException("Index " + index + ", size " + size);
        }

        @Override
        public String toString() {
            return Arrays.toString(Arrays.copyOf(data, size));
        }
    }

    public static void main(String[] args) {
        MyArrayList<String> team = new MyArrayList<>();
        for (String n : new String[]{"Sara", "Oliver", "Leah", "Alex", "Joan"}) team.add(n);
        team.add(1, "Will");
        System.out.println(team + " size=" + team.size());
        System.out.println("removed " + team.remove(0) + " -> " + team);
        System.out.println("get(2) = " + team.get(2));
    }
}
