package com.example.oops;

public class boxing1 {
    public static void main(String[] args) {
        int x = 100;
        int y = 100;
        System.out.println(x == y);

        Integer a = 200;
        Integer b = 200;
        // a == b if a and b point to same referance
//        System.out.println(a.intValue() == b.intValue());
        System.out.println(a.equals(b));
    }
}
