package com.example.oops;

public class stat {
    public static void main(String[] args) {
        A a = new B();
//        a.fun();
        System.out.println(a.getX());
    }
}
// --> Polymorphism <--
//Static --> they belong to class and not to object
//Private methods can not be overriden
//Final methods can not be overriden

// Field / variables they can not be polymorphism
// Final --> class ?? --> you cannot be polymorphism

//class A {
//    static void fun() {
//        System.out.println("hello");
//    }
//
//    private void fun2() {
//        System.out.println("hello");
//    }
//
//    final void fun3() {
//        System.out.println("hello");
//    }
//}
//
//class B extends A {
//    static void fun() {
//        System.out.println("by");
//    }

/// /    void  fun3(){
/// /        System.out.println("by");
/// /    }
//}
class A {

//    int x = 10;

    int getX() {
        return 5;
    }
}

class B extends A {

    //    int x = 12;
    int getX() {
        return 6;
    }
}
