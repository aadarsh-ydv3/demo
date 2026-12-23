package com.example.oops.colletionFram;

import java.util.function.Consumer;

public class consumer38 {
    public static void main(String[] args) {
        // print  (string)
        Consumer<String> printName = System.out::println;
        Consumer<String> printUpperCase = s -> System.out.println(s.toUpperCase());

        Consumer<String> pipeline = printName.andThen(printUpperCase);

        pipeline.accept("Hello");
    }
}
