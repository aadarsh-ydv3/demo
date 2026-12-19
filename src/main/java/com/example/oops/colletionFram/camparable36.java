package com.example.oops.colletionFram;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class camparable36 {
    public static void main(String[] args) {
        List<Student> list = new ArrayList<>();

        list.add(new Student("Aadarsh", 95));
        list.add(new Student("Binita", 85));
        list.add(new Student("Riya", 56));
        list.add(new Student("Riya", 56));

        Collections.sort(list); // ascending

        for (Student student : list) {
            System.out.println(student.name + " , " + student.marks);
        }

        // System.out.println(list);

//        List<Integer> list2 = new ArrayList<>();
//        list2.add(10);
//        list2.add(2);
//        list2.add(30);
//
//        Collections.sort(list2);
//
//        System.out.println(list2);

    }
}

class Student implements Comparable<Student> {
    String name;
    int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;

    }

    @Override
    public int compareTo(Student other) {
        if (this.marks > other.marks) {
            return this.marks - other.marks;
        }
        return other.marks - this.marks;
    }
}

// this.marks - other.marks;
// < 0 : this.marks , other.marks
// > 0 : other.marks , this.marks
