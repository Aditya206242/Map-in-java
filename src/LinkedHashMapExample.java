import java.util.LinkedHashMap;
import java.util.Map;

// LinkedHashMap is an ordered map (it maintains insertion order)
public class LinkedHashMapExample {

    public static void main(String[] args) {

        Map<Integer, String> map1 = new LinkedHashMap<>();

        map1.put(107, "Guava");
        map1.put(103, "Mango");
        map1.put(101, "Banana");
        map1.put(104, "PineApple");
        map1.put(105, "Apple");

        // LinkedHashMap allows one null key
        map1.put(null, "Pomegranate");

        // If the same key is inserted again, the old value is replaced
        map1.put(103, "Pomegranate");

        // Duplicate values are allowed but keys remain unique
        map1.put(106, "Mango");

        // LinkedHashMap allows multiple null values
        map1.put(111, null);
        map1.put(102, null);

        System.out.println("map1 is: " + map1);

        // remove(key) removes the key and its value
        map1.remove(101);
        System.out.println("\nAfter removing 101..");
        System.out.println("map1 is: " + map1);

        // Traversing LinkedHashMap using entrySet()
        for (Map.Entry<Integer, String> m1 : map1.entrySet()) {
            System.out.println("key is: " + m1.getKey() + " ----- value is: " + m1.getValue());
        }
    }
}
