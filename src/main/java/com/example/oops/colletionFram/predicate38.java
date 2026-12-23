package com.example.oops.colletionFram;

import java.util.function.Predicate;

public class predicate38 {
    public static void main(String[] args) {
        Predicate<Integer> isGreater = i -> i > 100;
        Predicate<Integer> isEven = i -> i % 2 == 0;

        //System.out.println(isGreater.and(isEven).test(102));

        Predicate<Integer> isOdd = isEven.negate();

        System.out.println(isOdd.test(55));

        // and() ---> &&
        // or() --->||
        // negate() --> !
    }
}
