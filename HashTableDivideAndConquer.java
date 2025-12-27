// L00170935- Cashel Mc Daid
// Part 3 Hashing Algorithms with Divide and Conquer Approach

public class HashTableDivideAndConquer {
    private String[] table;
    private int capacity;
    private int size;

    private static final double MAX_LOAD_FACTOR = 0.75;

    // Constructor to initialize the hash table with a given capacity
    public HashTableDivideAndConquer(int capacity) {
        this.capacity = Math.max(1, capacity);
        this.table = new String[this.capacity];
        this.size = 0;
    }

    // Simple hash function to map a string key to an index
    private int hash(String key) {
        if (key == null) return 0;
        int h = 0;
        for (int i = 0; i < key.length(); i++) {
            h = 31 * h + key.charAt(i);
        }
        return (h & 0x7fffffff) % capacity;
    }

    // Insert a key into the hash table
    public void insert(String key) {
        if (key == null) return;

        if (((double) (size + 1)) / capacity > MAX_LOAD_FACTOR) {
            resize();
        }

        int idx = hash(key);
        for (int i = 0; i < capacity; i++) {
            int probe = (idx + i) % capacity;

            if (table[probe] == null) {
                table[probe] = key;
                size++;
                return;
            }

            if (table[probe].equals(key)) {
                return;
            }
        }
    }

    // Search for a key in the hash table
    public boolean search(String key) {
        if (key == null) return false;

        int idx = hash(key);
        for (int i = 0; i < capacity; i++) {
            int probe = (idx + i) % capacity;

            if (table[probe] == null) {
                return false;
            }

            if (table[probe].equals(key)) {
                return true;
            }
        }
        return false;
    }

    // Delete a key from the hash table
    public void delete(String key) {
        if (key == null) return;

        int idx = hash(key);
        for (int i = 0; i < capacity; i++) {
            int probe = (idx + i) % capacity;

            if (table[probe] == null) {
                return;
            }

            if (table[probe].equals(key)) {
                table[probe] = null;
                size--;
                rehash();
                return;
            }
        }
    }

    // Divide and Conquer Resize: Rehash the table by dividing the task into smaller chunks
    private void resize() {
        String[] old = table;
        int oldCapacity = capacity;

        capacity = oldCapacity * 2;
        table = new String[capacity];
        size = 0;

        rehashRange(old, 0, oldCapacity - 1);
    }

    private void rehashRange(String[] old, int left, int right) {
        if (left > right) return;

        if (left == right) {
            if (old[left] != null) {
                insert(old[left]);
            }
            return;
        }

        int mid = left + (right - left) / 2;
        rehashRange(old, left, mid);
        rehashRange(old, mid + 1, right);
    }

    // Rehash remaining elements to fill gaps after a deletion (Divide and Conquer Approach)
    private void rehash() {
        String[] old = table;
        int oldCapacity = capacity;

        table = new String[capacity];
        size = 0;

        rehashRange(old, 0, oldCapacity - 1);
    }

    // Print the hash table for debugging
    public void printTable() {
        System.out.printf("Capacity: %d | Size: %d | Load factor: %.2f%n",
                capacity, size, (double) size / capacity);

        for (int i = 0; i < capacity; i++) {
            System.out.println(i + ": " + table[i]);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        HashTableDivideAndConquer unihashTable = new HashTableDivideAndConquer(20);

        // Insert keys
        unihashTable.insert("ATU Letterkenny");
        unihashTable.insert("ATU Killybegs");
        unihashTable.insert("ATU Sligo");
        unihashTable.insert("ATU Galway Mayo");
        unihashTable.insert("ATU Killybegs"); //add 15 more sample university campuses

        unihashTable.insert("Harvard University");
        unihashTable.insert("University of Oxford");
        unihashTable.insert("University of Cambridge");
        unihashTable.insert("MIT");
        unihashTable.insert("Stanford University");
        unihashTable.insert("Yale University");
        unihashTable.insert("Princeton University");
        unihashTable.insert("Columbia University");
        unihashTable.insert("UCLA");
        unihashTable.insert("UC Berkeley");
        unihashTable.insert("University of Chicago");
        unihashTable.insert("Caltech");
        unihashTable.insert("Imperial College London");
        unihashTable.insert("ETH Zurich");
        unihashTable.insert("National University of Singapore");

        // Print the hash table
        unihashTable.printTable();

        // Search for a key 
        System.out.println("Is 'ATU Sligo' in the table? " + unihashTable.search("ATU Sligo"));  // true 
        System.out.println("Is 'ATU Dundalk' in the table? " + unihashTable.search("ATU Dundalk"));  // false 

        // Delete a key
        unihashTable.delete("ATU Galway Mayo");
        unihashTable.printTable();
    }
}
