package com.example.oops.colletionFram;

import java.util.function.Function;

public class funtion38 {
    public static void main(String[] args) {
        Function<Integer, Integer> squre = x -> x * x;

        System.out.println(squre.apply(5));
    }
}
