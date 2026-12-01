package com.example.oops;

interface Vehicle {
    static void brake() {
        System.out.println("Vehicle Braking");
    }

    default void drive() {
        System.out.println("Vehicle Driving");
        Accelerate();
    }

    // After java 9 ke bad se private function bhi aa sakta h
    private void Accelerate() {
        System.out.println("Vehicle Accelerating");
    }
}

// After java 8

public class interfa5 {
    public static void main(String[] args) {
        Vehicle v = new Car7();
        v.drive();
//        Vehicle.brake();
    }
}

class Car7 implements Vehicle {
//    @Override
//    public void drive() {
//        System.out.println("Car Driving");
//    }
}