package com.example.oops;

public class staticNested {
    public static void main(String[] args) {
        Outer outer = new Outer();

        Outer.Inner inner = new Outer.Inner(outer);
        // inner.fun(outer);
        inner.fun();
    }
}

//Static Nested Class
class Outer {

    private static int x = 4;
    int y; // Acces in directly not directaly

    static class Inner {

        Outer outer;

        Inner(Outer outer) {
            this.outer = outer;
        }

        void fun() { // Outer outer
            System.out.println(x);
            System.out.println(outer.y);
        }
    }
}

class BankAccounts {

    public double computeInterest(double principal) {
        return InterestCalculator.calculatorYearly(principal, 0.09);
    }

    private static class InterestCalculator {
        static double calculatorYearly(double principal, double rate) {
            return InterestCalculator.calculatorYearly(principal, rate);
        }
    }
}

// Use cases of static nested classes
/*
1. As helper class for any outer class
2. Builder design pattern
3. If you want to have static methode inside a nested class
4. Request / Response DTO

*/

