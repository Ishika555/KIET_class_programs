// File: StaticExample.java
package staticmembers;

class Counter {
    static int count = 0; // shared by all objects

    Counter() {
        count++; // increases for every new object
    }

    static void showCount() {
        System.out.println("Total objects created: " + count);
    }
}

public class StaticExample {
    public static void main(String[] args) {
        new Counter();
        new Counter();
        new Counter();

        // calling static method without object
        Counter.showCount();
    }
}
