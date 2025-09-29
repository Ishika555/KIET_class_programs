// File: ComparableExample.java
package sorting;

import java.util.*;

class Student implements Comparable<Student> {
    String name;
    int marks;

    Student(String n, int m) {
        name = n;
        marks = m;
    }

    // sort by marks
    public int compareTo(Student s) {
        return this.marks - s.marks;
    }

    public String toString() {
        return name + " - " + marks;
    }
}

public class ComparableExample {
    public static void main(String[] args) {
        ArrayList<Student> list = new ArrayList<>();
        list.add(new Student("Ishika", 90));
        list.add(new Student("Ankit", 80));
        list.add(new Student("Riya", 95));

        Collections.sort(list); // uses compareTo()
        System.out.println("Sorted by marks: " + list);
    }
}
