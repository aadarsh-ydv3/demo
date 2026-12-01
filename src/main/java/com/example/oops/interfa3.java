package com.example.oops;

interface A1 {
    void fun1();
}

// Multiple inheritance

interface B1 extends A1 {
    default void fun1() {
        System.out.println("B1");
    }
}

interface C1 extends A1 {
    default void fun1() {
        System.out.println("C1");
    }
}

public class interfa3 {
    public static void main(String[] args) {
        D1 d = new D1();
        d.fun1();
    }
}

class D1 implements B1, C1 {
    @Override
    public void fun1() {
        B1.super.fun1();
        C1.super.fun1();
        System.out.println("D1");
    }
}

