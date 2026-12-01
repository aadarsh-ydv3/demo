package com.example.oops;

interface Animal1 {
    void eat();
}
// Interface inheritance

interface Dog2 extends Animal1 {
    void bark();
}

public class interf4 {
    public static void main(String[] args) {

    }
}

class Animal2 implements Dog2 {
    @Override
    public void eat() {
        System.out.println("Eating");
    }

    @Override
    public void bark() {
        System.out.println("Barking");
    }
}
