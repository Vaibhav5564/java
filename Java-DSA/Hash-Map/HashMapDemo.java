
import java.util.*;

public class HashMapDemo {
    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();

        // 1. put() - Insert key-value pair
        map.put(101, "Vaibhav");
        map.put(102, "Rahul");
        map.put(103, "Amit");
        map.put(104, "Priya");

        System.out.println("HashMap: " + map);

        // 2. get() - Retrieve value using key
        System.out.println("Value of key 101: " + map.get(101));

        // 3. getOrDefault()
        System.out.println("Key 105: " + map.getOrDefault(105, "Not Found"));

        // 4. put() - Update existing key
        map.put(101, "Vaibhav Adsul");
        System.out.println("After update: " + map);

        // 5. putIfAbsent()
        map.putIfAbsent(105, "Sneha");
        System.out.println("After putIfAbsent(): " + map);

        // 6. containsKey()
        System.out.println("Contains key 102: " + map.containsKey(102));

        // 7. containsValue()
        System.out.println("Contains Rahul: " + map.containsValue("Rahul"));

        // 8. remove()
        map.remove(104);
        System.out.println("After remove(): " + map);

        // 9. keySet() - Get all keys
        System.out.println("Keys: " + map.keySet());

        // 10. values() - Get all values
        System.out.println("Values: " + map.values());

        // 11. entrySet() - Get key-value pairs
        System.out.println("Entries:");

        for(Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println(
                entry.getKey() + " = " + entry.getValue()
            );
        }

        // 12. replace()
        map.replace(102, "Rahul Sharma");
        System.out.println("After replace(): " + map);

        // 13. size()
        System.out.println("Size: " + map.size());

        // 14. isEmpty()
        System.out.println("Is Empty: " + map.isEmpty());

        // 15. clear()
        map.clear();
        System.out.println("After clear(): " + map);
    }
}
