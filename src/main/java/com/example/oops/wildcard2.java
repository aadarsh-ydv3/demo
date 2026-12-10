package com.example.oops;

import java.util.ArrayList;
import java.util.List;

// Generics with Lower bound (super)

public class wildcard2 {
    public static void main(String[] args) {
        List<Animal6> animals = new ArrayList<>();
        animals.add(new Animal6());
        animals.add(new Animal6());

        fun(animals);
    }

    public static void fun(List<? super Animal6> values) {
        // writing
        values.add(new Animal6());
        values.add(new Dog6());
        values.add(new Labrador());
        values.add(new Cat());

        // Reading not allowed
//       for(Animal6 : values){
//
//       }
        // one way reading allowed
        for (Object obj : values) {
            Animal6 a = (Animal6) obj;
            a.eat();
        }
    }
}

class Animal6 {
    void eat() {
        System.out.println("Animal eat");
    }

    void walk() {
        System.out.println("Animal walk");
    }
}

class Dog6 extends Animal6 {
    @Override
    void eat() {
        System.out.println("Dog eat");
    }

    void bark() {
        System.out.println("Dog eat");
    }

}

class Labrador extends Animal6 {
    @Override
    void eat() {
    }
}

class Cat extends Animal6 {

}
