// File: InheritanceExample.java
package inheritance;

class Animal {
    void eat() {
        System.out.println("Animal is eating...");
    }
}

class Dog extends Animal { // Dog inherits from Animal
    void bark() {
        System.out.println("Dog is barking...");
    }
}

public class InheritanceExample {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();  // inherited method
        d.bark(); // own method
    }
}
