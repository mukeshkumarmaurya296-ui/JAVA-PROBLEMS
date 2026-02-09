class Vehicle {
    void startEngine() {
        System.out.println("Vehicle engine starts");
    }
}

class Car extends Vehicle {
    void startEngine() {
        System.out.println("Car engine starts");
    }
}

class Bike extends Vehicle {
    void startEngine() {
        System.out.println("Bike engine starts");
    }
}

public class vehicle{
    public static void main(String[] args) {
        Vehicle[] vehicles = { new Car(), new Bike() };

        for (Vehicle v : vehicles) {
            v.startEngine();
        }
    }
}