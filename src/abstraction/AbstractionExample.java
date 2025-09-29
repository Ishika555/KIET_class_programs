// File: AbstractionExample.java
package abstraction;

// Abstract class cannot be instantiated
abstract class Shape {
    abstract void draw(); // abstract method (no body)
    void info() { // normal method
        System.out.println("This is a shape.");
    }
}

class Circle extends Shape {
    // must override abstract method
    @Override
    void draw() {
        System.out.println("Drawing a circle...");
    }
}

public class AbstractionExample {
    public static void main(String[] args) {
        Shape s = new Circle(); // reference of abstract class
        s.info();
        s.draw();
    }
}
