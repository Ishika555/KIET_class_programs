// File: ArrayListExample.java
package collections;

import java.util.ArrayList;

public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Apple");
        fruits.add("Mango");
        fruits.add("Banana");

        System.out.println("Fruits: " + fruits);

        // Access with index
        System.out.println("First fruit: " + fruits.get(0));

        // Loop through list
        for (String f : fruits) {
            System.out.println(f);
        }
    }
}
