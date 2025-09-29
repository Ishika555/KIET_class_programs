// File: StackExample.java
package collections;

import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        Stack<String> stack = new Stack<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");

        System.out.println("Stack: " + stack);
        System.out.println("Top element: " + stack.peek());

        stack.pop(); // remove top
        System.out.println("After pop: " + stack);
    }
}
