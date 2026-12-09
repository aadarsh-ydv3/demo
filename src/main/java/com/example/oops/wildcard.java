package com.example.oops;

import java.util.ArrayList;
import java.util.List;

public class wildcard {
    public static void main(String[] args) {

        List<Dog4> dogs = new ArrayList<>();
        dogs.add(new Dog4());
        dogs.add(new Dog4());

        fun(dogs);

//        List<Animal4> animals = new ArrayList<>();
//        animals.add(new Animal4());
//        animals.add(new Animal4());
//
//        fun(animals);
    }
//   static void fun(List<Animal4> aniamls){
//        for(Animal4 aniaml:aniamls){
//            aniaml.eat();
//        }
//    }

    static void fun(List<?> values) {
//        for(Object obj:values){
//            System.out.println(obj.getClass().getName());
//        }
        // values.add(new Dog());  //wrong

        Object obj = values.get(0);
        System.out.println(obj.getClass().getName());
    }
}

class Animal4 {
    void eat() {
        System.out.println("Animal eat");
    }

    void walk() {
        System.out.println("Animal walk");
    }
}

class Dog4 extends Animal4 {
    void bark() {
        System.out.println("Dog eat");
    }

}
