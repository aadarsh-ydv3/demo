package com.example.oops;

public class casting {
    public static void main(String[] args) {
        // Upcasting
        String s = "Hello";
        Object obj = s;

        // System.out.println(obj);

        // Down casting
        Object obj1 = "Aadarsh";
        String s1 = (String) obj1;

        System.out.println(s1);

        Object obj2 = 10;
        String s2 = (String) obj2;

        System.out.println(s2);
    }
}
