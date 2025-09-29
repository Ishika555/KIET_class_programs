// File: ConstructorExample.java
package constructors;

// Class with constructor
class Car {
    String model;
    int year;

    // Constructor: special method called when object is created
    Car(String m, int y) {
        model = m;
        year = y;
    }

    void showDetails() {
        System.out.println("Model: " + model + ", Year: " + year);
    }
}

public class ConstructorExample {
    public static void main(String[] args) {
        // When we create object, constructor is called automatically
        Car c1 = new Car("Tesla Model S", 2023);
        c1.showDetails();
    }
}
