/* File: ThrowThrowsExample.java */
package exceptions;

class AgeCheck {
    // 'throws' declares that this method might throw an exception
    void checkAge(int age) throws Exception {
        if (age < 18) {
            // 'throw' creates and throws the exception
            throw new Exception("You must be 18 or older!");
        } else {
            System.out.println("Access granted ✅");
        }
    }
}

public class ThrowThrowsExample {
    public static void main(String[] args) {
        AgeCheck ac = new AgeCheck();
        try {
            ac.checkAge(16); // Exception thrown
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
