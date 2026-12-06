package com.example.oops.obj;

public class String2 {
    public static void main(String[] args) {
        String s1 = "Hel" + "lo"; //Hello
        String s2 = "Hello";

        // System.out.println(s1 == s2); // true

        String s3 = "Hello";
        String s4 = s3 + "Hello";
        String s5 = "Hello World";

        // System.out.println(s4 == s5); // true

        String s6 = "Hello";
        String s7 = s6;

        //System.out.println(s6 == s7);

        String s8 = "Hello";
        s8 = "World";

        //System.out.println(s8); // World

        String s9 = new String("Hello");
        String s10 = "Hello";

        System.out.println(s9 == s10); // false
    }
}
