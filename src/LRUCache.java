
import java.util.HashMap;
import java.util.Map;

public class LRUCache<K,V> {
    private final int capacity;
    private final Map<K,Node<K,V>> map;

    private Node<K,V> head;
    private Node<K,V> tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
    }

    private void addToHead(Node<K,V> node) {
        node.prev = null;
        node.next = head;

        if (head != null) {
            head.prev = node;
        }
        head =  node;

        if (tail == null) {
            tail = node;
        }
    }
    private void removeNode(Node<K,V> node) {
        if (node.prev !=  null) {
            node.prev.next =  node.next;
        } else {
            head = node.next;
        }

        if (node.next != null) {
            node.next.prev =  node.prev;
        } else {
            tail = node.prev;
        }
    }

    private void moveToHead(Node<K,V> node) {
        removeNode(node);
        addToHead(node);
    }

    public V get(K key) {
        Node<K,V> node = map.get(key);
        if (node == null) {
            return null;
        }
        moveToHead(node);
        return node.value;  
    }

    public void put(K key , V value) {
        Node<K,V> node = map.get(key);
        if (node != null) {
            node.value =  value;
            moveToHead(node);
            return;
        }
        Node<K,V> newNode =  new Node<>(key, value);
        if (map.size() == capacity) {
            map.remove(tail.key);
            removeNode(tail);
        }
        map.put(key, newNode);
        addToHead(newNode);
    }
}