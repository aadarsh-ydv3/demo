package com.example.oops.obj;

import java.util.Objects;

public class allMethode {
    public static void main(String[] args) throws CloneNotSupportedException {
        Student student = new Student();

        student.name = "Aadarsh";
        student.age = 23;

        // System.out.println(student);  //toString()

        Student student1 = new Student();

        student1.name = "Aadarsh";
        student1.age = 23;

//        System.out.println(student.equals(student1)); // student == student1
//
//        System.out.println(student.hashCode() ==  student1.hashCode());

//        System.out.println(student.getClass().getName());
//        System.out.println(student1.getClass().getName());
//
//        System.out.println(student instanceof Student); // Object

        Student student2 = (Student) student.Clone();

        System.out.println(student1.name);
        System.out.println(student1.age);

    }
}

// instanceOf Operator --> check if an object is instance of a class or any of its subClass

class Student implements Cloneable {  // extents  Object
    String name;
    int age;

    @Override
    public String toString() {
        return (name + ",  " + age);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;

        if (obj == null) {
            return false;
        }

        // Check if both classes are of type student
        // If Not check  --> ClassCastExceptions

        if (obj.getClass() != this.getClass()) {
            return false;
        }
        Student student = (Student) obj;
        return this.name.equals(student.name) && this.age == student.age;
    }

    public int hashCode() {
//        int result = 17;
//        result = result * 31 + (name==null ? 0 :name.hashCode());
//        result = result * 31 + age;
//        return result;

        return Objects.hash(name, age);
    }

    protected Object Clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
