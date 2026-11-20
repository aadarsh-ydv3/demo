package com.example.oops;

public class absruct1 {
    public static void main(String[] args) {
        Animal a = new Dog("Gaja");
        a.makeSound();
    }
}

abstract class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    abstract void makeSound();

    final void sleep() {
        System.out.println("Sleeping");
    }
}

class Dog extends Animal {
    Dog(String name) {
        super(name);
    }

    @Override
    void makeSound() {
        System.out.println("Making barking sound");
    }
}