package com.example.oops;

import java.util.ArrayList;
import java.util.List;

// Wildcard with upper bound (extendss)

public class wildcard1 {
    public static void main(String[] args) {
        List<Dog5> dogs = new ArrayList<>();
        dogs.add(new Dog5());
        dogs.add(new Dog5());

//        List<Animal5> animals = new ArrayList<>();
//        animals.add(new Animal5());
//        animals.add(new Animal5());

        // List<Integer> nums = new ArrayList<>();

        wild(dogs);

    }

    static void wild(List<? extends Animal5> values) {
        for (Animal5 animal5 : values) {
            animal5.eat();
        }
    }
}

class Animal5 {
    void eat() {
        System.out.println("Animal eat");
    }

    void walk() {
        System.out.println("Animal walk");
    }
}

class Dog5 extends Animal5 {
    @Override
    void eat() {
        System.out.println("Dog eat");
    }

    void bark() {
        System.out.println("Dog eat");
    }

}
