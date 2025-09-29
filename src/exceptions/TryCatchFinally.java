// File: TryCatchFinally.java
package exceptions;

public class TryCatchFinally {
    public static void main(String[] args) {
        try {
            /* ArithmeticException */
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed!");
        } finally {
            System.out.println("This will always run (cleanup code here).");
        }
    }
}
