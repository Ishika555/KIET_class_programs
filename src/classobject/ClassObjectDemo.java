// File: ClassObjectDemo.java
package classobject;

class Dog {
    String name;
    int age;

    void bark() {
        System.out.println(name + " is barking!");
    }
}

public class ClassObjectDemo {
    public static void main(String[] args) {
        Dog d1 = new Dog();   // object 1
        d1.name = "Tommy";
        d1.age = 2;

        Dog d2 = new Dog();   // object 2
        d2.name = "Bruno";
        d2.age = 3;

        d1.bark();
        d2.bark();
    }
}
