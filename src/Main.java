public class Main {
    public static void main(String[] args) {
        LRUCache<Integer,String> cache = new LRUCache<>(2);
        cache.put(1, "101");
        cache.put(2, "201");
        System.out.println(cache.get(1)); // 10

        cache.put(3, "301"); // evicts key 2
        System.out.println(cache.get(2)); // null

        cache.put(4, "401"); // evicts key 1
        System.out.println(cache.get(1)); // null
        System.out.println(cache.get(3)); // 30
        System.out.println(cache.get(4)); // 40
    }
}