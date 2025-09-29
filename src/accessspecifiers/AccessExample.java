// File: AccessExample.java
package accessspecifiers;

class Person {
    public String name = "Ishika";     // accessible everywhere
    private int age = 19;              // accessible only inside this class
    protected String city = "Ghaziabad"; // accessible in same package + subclasses
    String hobby = "Reading";          // default: same package only

    public void showDetails() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);      // allowed (inside same class)
        System.out.println("City: " + city);
        System.out.println("Hobby: " + hobby);
    }
}

public class AccessExample {
    public static void main(String[] args) {
        Person p = new Person();
        p.showDetails();

        // p.age = 20;  ERROR - private variable can't be accessed here
        System.out.println("Name (public): " + p.name);
    }
}
