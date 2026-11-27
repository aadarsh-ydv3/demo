package com.example.oops.obj;

public class examp {
    public static void main(String[] args) {

        Animal a = new Animal();
        Dog d = new Dog();

        System.out.println(a.getClass().getName());
        System.out.println(d.getClass().getName());

        System.out.println(a instanceof Animal);
        System.out.println(d instanceof Dog);
    }
}

class Animal {

}

class Dog extends Animal {
}
