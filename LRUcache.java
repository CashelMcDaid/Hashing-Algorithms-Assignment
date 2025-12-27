// L00170935- Cashel Mc Daid
// Part 4 

import java.util.HashMap; 
 
class LRUCache { 
    // Node class for doubly linked list 
    class Node { 
        int key, value; 
        Node prev, next; 
         
        Node(int key, int value) { 
            this.key = key; 
            this.value = value; 
        } 
    } 
 
    private HashMap<Integer, Node> cache; 
    private int capacity, size; 
    private Node head, tail; 
 
    // Constructor 
    public LRUCache(int capacity) { 
        this.capacity = capacity;
        this.size = 0;
        this.cache = new HashMap<>();

        head = new Node(-1, -1);
        tail = new Node(-1, -1);
        head.next = tail;
        tail.prev = head;
    } 
 
    // Move a node to the front (most recently used) 
    private void moveToFront(Node node) { 
        remove(node);
        addToFront(node);
    } 
 
    // Add a node to the front of the list 
    private void addToFront(Node node) { 
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    } 
 
    // Remove a node from the list 
    private void remove(Node node) { 
        node.prev.next = node.next;
        node.next.prev = node.prev;
    } 
 
    // Get the value of a key if it exists in the cache 
    public int get(int key) { 
        Node hit = cache.get(key);
        if (hit == null) {
            return -1;  // Key not found 
        }
        moveToFront(hit);
        return hit.value;
    } 
 
    // Insert a key-value pair into the cache 
    public void put(int key, int value) { 
        Node found = cache.get(key);

        if (found != null) {
            found.value = value;
            moveToFront(found);
            return;
        }

        if (size == capacity) {
            Node lruNode = tail.prev;
            cache.remove(lruNode.key);
            remove(lruNode);
            size--;
        }

        Node fresh = new Node(key, value);
        addToFront(fresh);
        cache.put(key, fresh);
        size++;
    } 
 
    // Print the cache for debugging 
    public void printCache() { 
        Node walk = head.next;
        System.out.print("Cache (MRU -> LRU): ");
        while (walk != tail) {
            System.out.print("[" + walk.key + "=" + walk.value + "] ");
            walk = walk.next;
        }
        System.out.println();
    } 
 
    // Main method to test the LRU Cache implementation 
    public static void main(String[] args) { 
        LRUCache lruCache = new LRUCache(20);  // Cache capacity of 3 originally but changed because of 4A
         
        // Insert items 
        lruCache.put(1, 102345); 
        lruCache.put(2, 102342); 
        lruCache.put(3, 102303); 
        lruCache.printCache();   
         
        // Access key 2 (this will make key 2 the most recently used) 
        System.out.println("Get 2: " + lruCache.get(2));  // Should return 2 
        lruCache.printCache();   
 
        // Insert a new key, which will evict key 1 (the LRU) 
        lruCache.put(4, 105444); 
        lruCache.printCache();   
 
        // Access key 3 
        System.out.println("Get 3: " + lruCache.get(3));   
        lruCache.printCache();   
 
        // Insert another new key, which will evict key 2 (the LRU) 
        lruCache.put(5, 103455); 
        lruCache.printCache();   
    } 
}
