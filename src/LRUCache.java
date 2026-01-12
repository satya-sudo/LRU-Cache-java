
import java.util.HashMap;
import java.util.Map;

public class LRUCache {
    private final int capacity;
    private final Map<Integer,Node> map;

    private Node head;
    private Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
    }

    private void addToHead(Node node) {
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
    private void removeNode(Node node) {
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

    private void moveToHead(Node node) {
        removeNode(node);
        addToHead(node);
    }

    public int get(int key) {
        Node node = map.get(key);
        if (node == null) {
            return -1;
        }
        moveToHead(node);
        return node.value;  
    }

    public void put(int key , int value) {
        Node node = map.get(key);
        if (node != null) {
            node.value =  value;
            moveToHead(node);
            return;
        }
        Node newNode =  new Node(key, value);
        if (map.size() == capacity) {
            map.remove(tail.key);
            removeNode(tail);
        }
        map.put(key, newNode);
        addToHead(newNode);
    }
}