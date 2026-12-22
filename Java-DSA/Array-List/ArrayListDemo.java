
import java.util.*;

public class ArrayListDemo {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();

        // 1. add() - Add elements
        list.add("Java");
        list.add("Python");
        list.add("C++");
        list.add("Java");

        System.out.println("ArrayList: " + list);

        // 2. add(index, element) - Add at specific index
        list.add(1, "JavaScript");
        System.out.println("After add(index): " + list);

        // 3. get() - Access element
        System.out.println("Element at index 2: " + list.get(2));

        // 4. set() - Update element
        list.set(0, "Spring Boot");
        System.out.println("After set(): " + list);

        // 5. remove(index) - Remove by index
        list.remove(1);
        System.out.println("After remove(index): " + list);

        // 6. remove(object) - Remove by value
        list.remove("C++");
        System.out.println("After remove(object): " + list);

        // 7. contains() - Check element
        System.out.println("Contains Java: " + list.contains("Java"));

        // 8. size() - Number of elements
        System.out.println("Size: " + list.size());

        // 9. indexOf()
        System.out.println("Index of Java: " + list.indexOf("Java"));

        // 10. isEmpty()
        System.out.println("Is Empty: " + list.isEmpty());

        // 11. Iteration using for-each
        for(String value : list) {
            System.out.println(value);
        }

        // 12. clear() - Remove all elements
        list.clear();
        System.out.println("After clear(): " + list);
    }
}
