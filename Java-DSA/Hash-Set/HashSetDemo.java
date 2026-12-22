
import java.util.*;

public class HashSetDemo {
    public static void main(String[] args) {

        HashSet<String> set = new HashSet<>();

        // 1. add()
        set.add("Java");
        set.add("Python");
        set.add("C++");
        set.add("Java"); // Duplicate ignored

        System.out.println("HashSet: " + set);

        // 2. contains()
        System.out.println("Contains Java: " + set.contains("Java"));

        // 3. remove()
        set.remove("Python");
        System.out.println("After remove(): " + set);

        // 4. size()
        System.out.println("Size: " + set.size());

        // 5. isEmpty()
        System.out.println("Is Empty: " + set.isEmpty());

        // 6. Iteration
        for(String value : set) {
            System.out.println(value);
        }

        // 7. addAll() - Union
        HashSet<String> set2 = new HashSet<>();
        set2.add("Java");
        set2.add("React");
        set2.add("Node");

        HashSet<String> union = new HashSet<>(set);
        union.addAll(set2);
        System.out.println("Union: " + union);

        // 8. retainAll() - Intersection
        HashSet<String> intersection = new HashSet<>(set);
        intersection.retainAll(set2);
        System.out.println("Intersection: " + intersection);

        // 9. removeAll() - Difference
        HashSet<String> difference = new HashSet<>(set);
        difference.removeAll(set2);
        System.out.println("Difference: " + difference);

        // 10. clear()
        set.clear();
        System.out.println("After clear(): " + set);
    }
}
