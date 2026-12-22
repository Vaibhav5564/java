
import java.util.*;

public class LinkedListBuiltInFun{
    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<>();

        // 1. add()
        list.add("Java");
        list.add("Python");
        list.add("C++");

        System.out.println("LinkedList: " + list);

        // 2. addFirst()
        list.addFirst("HTML");
        System.out.println("After addFirst(): " + list);

        // 3. addLast()
        list.addLast("CSS");
        System.out.println("After addLast(): " + list);

        // 4. get()
        System.out.println("Element at index 2: " + list.get(2));

        // 5. getFirst() and getLast()
        System.out.println("First: " + list.getFirst());
        System.out.println("Last: " + list.getLast());

        // 6. remove(index)
        list.remove(1);
        System.out.println("After remove(index): " + list);

        // 7. remove(object)
        list.remove("C++");
        System.out.println("After remove(object): " + list);

        // 8. removeFirst() and removeLast()
        list.removeFirst();
        list.removeLast();
        System.out.println("After removing first and last: " + list);

        // 9. contains()
        System.out.println("Contains Java: " + list.contains("Java"));

        // 10. size()
        System.out.println("Size: " + list.size());

        // 11. push() and pop() - Stack operations
        list.push("Spring");
        System.out.println("After push(): " + list);

        System.out.println("Popped: " + list.pop());

        // 12. offer() and poll() - Queue operations
        list.offer("React");
        System.out.println("After offer(): " + list);

        System.out.println("Polled: " + list.poll());

        // 13. clear()
        list.clear();
        System.out.println("After clear(): " + list);
    }
}
