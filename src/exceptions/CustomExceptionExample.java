// File: CustomExceptionExample.java
package exceptions;

// Custom exception class
class LowBalanceException extends Exception {
    LowBalanceException(String msg) {
        super(msg);
    }
}

class Bank {
    void withdraw(int balance) throws LowBalanceException {
        if (balance < 1000) {
            throw new LowBalanceException("Balance too low!");
        }
        System.out.println("Withdrawal successful!");
    }
}

public class CustomExceptionExample {
    public static void main(String[] args) {
        Bank b = new Bank();
        try {
            b.withdraw(500); //  throws our custom exception
        } catch (LowBalanceException e) {
            System.out.println("Caught custom exception: " + e.getMessage());
        }
    }
}
