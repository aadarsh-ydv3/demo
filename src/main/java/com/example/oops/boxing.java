package com.example.oops;

public class boxing {
    public static void main(String[] args) {
        // Autoboxing
//        int x = 10;
//        Integer y = x; // Autoboxing
// //        Integer y = Integer.valueOf(x);
//
//        System.out.println(y);
//        System.out.println(x); // Unboxing
//
//
//        // Unboxing
// //        Integer a = new Integer(20);
// //        Integer a = Integer.valueOf(20);
//        Integer a = 20; // Autoboxing
//        int b = a; // Unboxing
//
//        System.out.println(b); // unboxing
//        System.out.println(a);
//        Integer  a = 10;
//        Integer  b = 20;
//
//        int sum = a + b;
//        System.out.println(sum);
        Integer x = null; // run time exception
        int y = x;

        System.out.println(y);
    }

    static void printInteger(int x) {
        System.out.println(x);
    }

}
// 1. Assignments
// 2. Method calss
// 3. Arithmatic Operation