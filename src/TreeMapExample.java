import java.util.Map;
import java.util.TreeMap;

// TreeMap stores keys in ascending order (sorted by natural ordering of keys)
// Null keys are NOT allowed, but multiple null values are allowed
public class TreeMapExample {

    public static void main(String[] args) {

        Map<Integer, String> map1 = new TreeMap<>();

        map1.put(107, "Guava");
        map1.put(103, "Mango");
        map1.put(101, "Banana");
        map1.put(104, "PineApple");
        map1.put(105, "Apple");

        // map1.put(null, "Pomegranate"); ❌ Not allowed in TreeMap (will throw NullPointerException)

        // If the same key is inserted again, old value gets replaced
        map1.put(103, "Pomegranate");

        // Duplicate values are allowed but keys remain unique
        map1.put(106, "Mango");

        // TreeMap allows multiple null values
        map1.put(111, null);
        map1.put(102, null);

        System.out.println("map1 is: " + map1);

        // remove(key) removes key and its value
        map1.remove(101);
        System.out.println("\nAfter removing 101..");
        System.out.println("map1 is: " + map1);

        // Traversing TreeMap using entrySet()
        for (Map.Entry<Integer, String> m1 : map1.entrySet()) {
            System.out.println("key is: " + m1.getKey() + " ----- value is: " + m1.getValue());
        }
    }
}
