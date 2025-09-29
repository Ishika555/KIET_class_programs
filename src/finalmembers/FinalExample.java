/* File: FinalExample.java */
package finalmembers;

final class Vehicle { //  cannot be inherited
    final int wheels = 4; // constant

    final void display() { //  cannot be overridden
        System.out.println("Vehicle with " + wheels + " wheels.");
    }
}

public class FinalExample {
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        v.display();
        // v.wheels = 6;  ERROR - final variable cannot change
    }
}
