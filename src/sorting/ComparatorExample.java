// File: ComparatorExample.java
package sorting;

import java.util.*;

class Employee {
    String name;
    int age;

    Employee(String n, int a) {
        name = n;
        age = a;
    }

    public String toString() {
        return name + " - " + age;
    }
}

public class ComparatorExample {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Ishika", 22));
        employees.add(new Employee("Aman", 19));
        employees.add(new Employee("Neha", 25));

        // Custom sorting by name
        Collections.sort(employees, new Comparator<Employee>() {
            public int compare(Employee e1, Employee e2) {
                return e1.name.compareTo(e2.name);
            }
        });

        System.out.println("Sorted by name: " + employees);
    }
}
