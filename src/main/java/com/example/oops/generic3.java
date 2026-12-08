package com.example.oops;

public class generic3 {
    public static void main(String[] args) {
//        Integer y= getResult(1);
//        System.out.println(y);
        printPair(11, "Hello"); // Type Inference


    }

    public static <T> T getResult(T x) {  //<T> Type parameter
        return x;
    }

    public static <T, U> void printPair(T first, U second) {
        System.out.println(first + "," + second);
    }
}
//  Generic methode
// <T> return Type methodName(T parameter(x)){
// }


