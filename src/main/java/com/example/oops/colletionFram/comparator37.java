package com.example.oops.colletionFram;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class comparator37 {
    public static void main(String[] args) {

        List<Student1> list = new ArrayList<>();
        list.add(new Student1("Aadarsh", 101, 95));
        list.add(new Student1("Binita", 102, 85));
        list.add(new Student1("Riya", 103, 56));
        list.add(new Student1("Nilesh", 104, 50));

//        Comparator<Student1> c1 = new SortByName();
//        Comparator<Student1> c2 = new SortByRllNO();
//        Comparator<Student1> c3 = new SortByMarks();

//        Collections.sort(list, new Comparator<Student1>() {
//            @Override
//            public int compare(Student1 s1, Student1 s2) {
//                //return s1.name.compareTo(s2.name);
//                //return s1.marks - s2.marks;
//                return s1.rollNo - s2.rollNo;
//            }
//        });

        Collections.sort(list, (s1, s2) -> s1.marks - s2.marks);

        for (Student1 s : list) {
            System.out.println(s.name + " , " + s.rollNo + " , " + s.marks);
        }
    }
}

//class SortByName implements Comparator<Student1> {
//    @Override
//    public int compare(Student1 s1, Student1 s2) {
//        return s1.name.compareTo(s2.name);
//    }
//}
//
//class SortByRllNO implements Comparator<Student1> {
//    @Override
//    public int compare(Student1 s1, Student1 s2) {
//        return s1.rollNo - s2.rollNo;
//    }
//}
//
//class SortByMarks implements Comparator<Student1> {
//    @Override
//    public int compare(Student1 s1, Student1 s2) {
//        return s1.marks - s2.marks;
//    }
//}


class Student1 {
    String name;
    int rollNo;
    int marks;

    public Student1(String name, int rollNo, int marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }
}
