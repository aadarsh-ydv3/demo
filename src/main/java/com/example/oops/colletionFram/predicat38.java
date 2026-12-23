package com.example.oops.colletionFram;

import java.util.function.Predicate;


public class predicat38 {
    public static void main(String[] args) {

        //Passed
        // adult --> age
        //eligibility --> event

        Predicate<Student3> passed = s -> s.marks >= 40;
        Predicate<Student3> isAdult = s -> s.age >= 18;

        Predicate<Student3> isEligible = passed.and(isAdult);

        System.out.println(isEligible.test(new Student3(50, 27)));

    }
}

class Student3 {
    int marks;
    int age;

    public Student3(int marks, int age) {
        this.marks = marks;
        this.age = age;
    }
}
