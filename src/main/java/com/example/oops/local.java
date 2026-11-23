package com.example.oops;

public class local {
    public static void main(String[] args) {
        Outer2 outer = new Outer2();
        outer.greet1();
    }
}

class Outer2 {

    //static private int x = 4;

    void greet1() {

        int y = 5;
        //y++  //Effectivly final variable
//        System.out.println("Hello");

        class Local {
            void sayHello() {
                System.out.println(y);
            }
        }
        Local local = new Local();
        local.sayHello();
    }
}


/*
Contractor
Methode
if
Loop
Static block
*/