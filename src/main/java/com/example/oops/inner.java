package com.example.oops;

public class inner {
    public static void main(String[] args) {
        Outer1 outer = new Outer1();

        // Outer1.Inner1 inner = new Outer1.Inner1();

        Outer1.Inner1 inner = outer.new Inner1();

        // Outer1.Inner1 inner = new Outer1().new Inner1(); // Use when does not need outer class

        inner.fun();
        inner.fun1();

    }
}

class Outer1 {
    int x = 10;

    class Inner1 {
        // int x = 20;

        // Outer outer;

        static int x = 10;

        static void fun1() { //  java 16 not allowed Static methode , static variable
            System.out.println("fun1");
        }

        void fun() {
            System.out.println(x);
            // System.out.println(Outer1.this.x);
        }
    }
}
