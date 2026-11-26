package com.example.oops;

public class immutable {
    public static void main(String[] args) {
        Collage4 collage = new Collage4("iitg", "up");

        Student7 s1 = new Student7(28, "Aadarsh", collage);

//        System.out.println(s1.getName());
//        System.out.println(s1.getAge());
//        System.out.println(s1.getCollage());


        System.out.println(s1.getCollage().name); // iitg

        s1.getCollage().name = "IITB";

        System.out.println(s1.getCollage().name); // iitb
    }
}

// Immutable (Not properly immutable )

final class Student7 {
    private final int age;
    private final String name;
    private final Collage4 collage;

    Student7(int age, String name, Collage4 collage) {
        this.age = age;
        this.name = name;
        this.collage = collage;
    }

    // Getters

    public int getAge() {
        return this.age;
    }

    public String getName() {
        return this.name;
    }

    public Collage4 getCollage() {
        return this.collage;
    }

//    class CSE1Student extends Student7{
//    }
}

// Mutable

class Collage4 {
    String name;
    String collage;

    Collage4(String name, String address) {
        this.name = name;
        this.collage = address;
    }
}