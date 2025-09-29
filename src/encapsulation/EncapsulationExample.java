// File: EncapsulationExample.java
package encapsulation;

class BankAccount {
    private double balance; // private data

    // public method to modify private data
    public void deposit(double amount) {
        balance += amount;
    }

    // public method to access private data
    public double getBalance() {
        return balance;
    }
}

public class EncapsulationExample {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount();
        acc.deposit(1000.50);
        System.out.println("Balance: " + acc.getBalance());
    }
}
