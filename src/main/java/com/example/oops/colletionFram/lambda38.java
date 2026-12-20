package com.example.oops.colletionFram;

@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

public class lambda38 {
    public static void main(String[] args) {
        Calculator c = (a, b) -> a + b;
        //int sum = c.calculate(5,7);

        print(5, 8, c); //((a , b) -> a + b)
    }

    public static void print(int a, int b, Calculator c) {
        System.out.println(c.calculate(a, b));
    }
}

//class Addition  implements Calculator {
//    @Override
//    public int calculate(int a, int b) {
//       return a + b;
//    }
//}