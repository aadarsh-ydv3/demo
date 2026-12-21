package com.example.oops.colletionFram;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;


public class funtion38 {
    public static void main(String[] args) {
        Function<Integer, Integer> squre = x -> x * x;

        //System.out.println(squre.apply(5));

        Consumer<Integer> print = x -> System.out.println(x);

//        print.accept(5);

        Supplier<Double> randomValue = () -> Math.random();

//        System.out.println(randomValue.get());

        Predicate<Integer> isEven = x -> x % 2 == 0;

        //System.out.println(isEven.test(0));

        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));

//        for(Integer i : list){
//            System.out.println(i);
//        }

        // list.forEach(x -> System.out.println(x));

        list.forEach(System.out::println);
    }
}
