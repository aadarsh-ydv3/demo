package com.example.oops;

public class immutable1 {
    public static void main(String[] args) {
        Collage5 collage = new Collage5("iitg", "up");

        Student8 s1 = new Student8(28, "Aadarsh", collage);

//        System.out.println(s1.getName());
//        System.out.println(s1.getAge());
//        System.out.println(s1.getCollage());


        System.out.println(s1.getCollage().name); // iitg

        s1.getCollage().name = "IITB";

        System.out.println(s1.getCollage().name); // iitb
    }
}

// Immutable
// Defensive copy of collage (Non-primitive)
final class Student8 {
    private final int age;
    private final String name;
    private final Collage5 collage;

    Student8(int age, String name, Collage5 collage) {
        this.age = age;
        this.name = name;
        this.collage = new Collage5(collage.name, collage.address);
    }

    // Getters

    public int getAge() {
        return this.age;
    }

    public String getName() {
        return this.name;
    }

    public Collage5 getCollage() {
        return new Collage5(this.collage.name, this.collage.address);  // defensive copy
    }

//    class CSE1Student extends Student7{
//    }
}

// Mutable

class Collage5 {
    public String address;
    String name;
    String collage;

    Collage5(String name, String address) {
        this.name = name;
        this.collage = address;
    }
}
