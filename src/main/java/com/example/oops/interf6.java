package com.example.oops;

interface A2 {
    default void fun() {
        System.out.println("A2");
    }
}

// Java Resolution priority rule

public class interf6 {
    public static void main(String[] args) {
        C2 c = new C2();
        c.fun();
    }
}

class B2 {
    public void fun() {
        System.out.println("B2");
    }
}

class C2 extends B2 implements A2 {
//    @Override
//    public void fun(){
//        System.out.println("C2");
    //}
}