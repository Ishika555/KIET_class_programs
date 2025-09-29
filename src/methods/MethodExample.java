/* File: MethodExample.java */
package methods;

// A class with methods
class Calculator {

    // Method with parameters and return type
    int add(int a, int b) {
        return a + b;
    }

    // Method with no return type (void)
    void greet() {
        System.out.println("Welcome to Calculator!");
    }
}

public class MethodExample {
    public static void main(String[] args) {
        Calculator calc = new Calculator(); // creating object

        calc.greet(); // calling void method

        // calling method with return value
        int sum = calc.add(5, 7);
        System.out.println("Sum = " + sum);
    }
}
