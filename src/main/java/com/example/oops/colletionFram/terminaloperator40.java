package com.example.oops.colletionFram;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;

public class terminaloperator40 {
    public static void main(String[] args) {
        // Terminal operator

        List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4, 5));

//        List<Integer> list2 = list.stream()
//        Set<Integer> set = list.stream()
//                .map(x -> x + 1)
//                //forEach(System.out::println);
//                //.toList();
//                .collect(Collectors.toSet ());
//
//        //list2.add(4);
//        System.out.println(set);

//        Optional<Integer> sum= list.stream()
//                .reduce((a,b) -> a + b);
//        System.out.println(sum.get());

//        int sum= list.stream()
//                .reduce(0,(a,b) -> a + b);
//        System.out.println(sum);

//        long num =list.stream()
//                .filter(x -> x > 3)
//                .count();
//        System.out.println(num);

//        Optional<Integer> num= list.stream()
//                .filter(x -> x > 3)
//                //.findFirst();
//                .findAny();
//
//        System.out.println(num.get());

//        boolean sum= list.stream()
//                .filter(x -> x > 3)
//                //.anyMatch(x -> x % 2 == 0)
//                //.allMatch(x -> x % 2 == 0);
//                .noneMatch(x -> x % 2 == 0);
//        System.out.println(sum);

//        int sum= list.stream()
//                .filter(x -> x > 3)
//                .mapToInt(x -> x)
//                .sum();
//        System.out.println(sum);

//        OptionalInt max= list.stream()
//                .filter(x  ->  x> 3)
//                .mapToInt(x -> x)
//                .max();
//        System.out.println(max.getAsInt());

        OptionalDouble average = list.stream()
                .filter(x -> x > 3)
                .mapToInt(x -> x)
                .average();
        System.out.println(average.getAsDouble());
    }
}
