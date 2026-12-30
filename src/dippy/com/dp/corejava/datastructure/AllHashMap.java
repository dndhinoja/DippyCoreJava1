package dippy.com.dp.corejava.datastructure;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;

public class AllHashMap {
    public static void main(String[] args) {
        //one null key/value allowed
        Map<String, String> hashMap = new HashMap<>();
        hashMap.put("1", "Apple");
        hashMap.put("2", "Banana");
        hashMap.put("3", "Cherry");

        //no null key/value allowed
        //synchronized and thread-safe

        //It is always good to choose ConcurrentHashmap over hashtable because it is more efficient and scalable.
        // ConcurrentHashMap allows concurrent read and write operations, while Hashtable locks the entire table for every operation,
        // which can lead to performance bottlenecks in multi-threaded environments.
        Map<String, String> concurrentHashMap = new ConcurrentHashMap<>();
        concurrentHashMap.put("1", "Dog");
        concurrentHashMap.put("2", "Elephant");
        concurrentHashMap.put("3", "Fox");

        //no null key/value allowed
        //preserve insertion order
        Map<String, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("1", "Grapes");
        linkedHashMap.put("2", "Honeydew");
        linkedHashMap.put("3", "Indian Fig");


        //Search time is O(log n) because it is implemented as a Red-Black tree, which is a self-balancing binary search tree.
        //TreeMap is useful when you need to maintain a sorted order of keys and perform range queries or ordered traversals.
        Map<String, String> map = new TreeMap<>();
        map.put("1", "Jackfruit");
        map.put("2", "Kiwi");
        map.put("3", "Lemon");
    }
}
