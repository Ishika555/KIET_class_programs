// File: PolymorphismExample.java
package polymorphism;

class Calculator {

    // Method Overloading (same name, different parameters)
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    // Method Overriding
    void sound() {
        System.out.println("Dog barks");
    }
}

public class PolymorphismExample {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println("Sum(2): " + c.add(2, 3));
        System.out.println("Sum(3): " + c.add(2, 3, 4));

        Animal a = new Dog(); // runtime polymorphism
        a.sound();
    }
}
