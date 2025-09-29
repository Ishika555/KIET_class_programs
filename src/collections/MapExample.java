// File: MapExample.java
package collections;

import java.util.*;

public class MapExample {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Apple");
        map.put(2, "Mango");
        map.put(3, "Banana");

        System.out.println("HashMap: " + map);
        System.out.println("Value for key 2: " + map.get(2));

        LinkedHashMap<Integer, String> linkedMap = new LinkedHashMap<>();
        linkedMap.put(10, "Orange");
        linkedMap.put(20, "Peach");
        System.out.println("LinkedHashMap: " + linkedMap);

        TreeMap<Integer, String> treeMap = new TreeMap<>();
        treeMap.put(3, "Three");
        treeMap.put(1, "One");
        treeMap.put(2, "Two");
        System.out.println("TreeMap (sorted by keys): " + treeMap);

        Hashtable<Integer, String> hashtable = new Hashtable<>();
        hashtable.put(11, "Alpha");
        hashtable.put(22, "Beta");
        System.out.println("Hashtable: " + hashtable);
    }
}
