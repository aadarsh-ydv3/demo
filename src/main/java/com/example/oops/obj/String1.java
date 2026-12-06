package com.example.oops.obj;

public class String1 {
    public static void main(String[] args) {
        String s1 = "Hello"; // Literal
        String s2 = "Hello";

        System.out.println(s1 == s2); // true

        String ss3 = new String("Hello"); // Using new operator
        String ss4 = new String("Hello");

        System.out.println(ss3 == ss4); // false

    }
}
