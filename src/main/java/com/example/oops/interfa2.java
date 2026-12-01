package com.example.oops;

interface MathConstant {
    double PI_VALUE = 3.14;
    int VALUE = 10;
    //void print();

}

// Variable inside interface

public class interfa2 {
    public static void main(String[] args) {
//        MathConstant r1 = new Random5();
//        r1.print();

        System.out.println(MathConstant.PI_VALUE);
    }

}

class Random5 implements MathConstant {
//    public void print(){
//        System.out.println(PI_VALUE);
//    }
}

