/* File: StudentDemo.java */
package classesdemo;

// A class is a blueprint for objects
class Student {
    // Fields (variables inside a class)
    String name;
    int age;

    // Method (function inside a class)
    void showInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

// Main class
public class StudentDemo {
    public static void main(String[] args) {
        // Creating an object (instance) of Student
        Student s = new Student();
        s.name = "Ishika";    // setting values
        s.age = 19;

        // Calling a method on the object
        s.showInfo();
    }
}
