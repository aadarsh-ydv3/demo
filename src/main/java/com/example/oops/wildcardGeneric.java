package com.example.oops;

public class wildcardGeneric {
    public static void main(String[] args) {
        // Invariant in Generic
//     Animal3 animal =  new Dog3();
//     animal.eat();
//     animal.walk();
//

//        List<Dog> dogs = new ArrayList<>();
//        List<Animal> animals = dogs;

        Dog3[] dogs = new Dog3[10];
        Animal3[] animals = dogs;

        animals[0] = new Dog3();
        animals[1] = new Dog3();
        animals[2] = new Dog3();
        animals[3] = new Dog3();
        animals[4] = new Animal3();

        for (Animal3 animal : animals) {

            if (animal == null) {
                continue;
            }

            animal.eat();
        }
    }
}

class Animal3 {
    void eat() {
        System.out.println("Animal eat");
    }

    void walk() {
        System.out.println("Animal walk");
    }
}

class Dog3 extends Animal3 {
    void bark() {
        System.out.println("Dog eat");
    }

}