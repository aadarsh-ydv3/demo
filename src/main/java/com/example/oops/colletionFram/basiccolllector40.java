package com.example.oops.colletionFram;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class basiccolllector40 {
    public static void main(String[] args) {
        // List<Integer> list = new ArrayList<>(List.of(1, 2, 3, 4, 5));
        List<String> list = new ArrayList<>(List.of("AA", "BBB", "CCCC", "DD", "EEE"));


//        List<Integer> list2 = list.stream()
//                .map(x -> x + 1)
//                .collect(Collectors.toList());
//        System.out.println(list2);

//        Set<Integer> list2 = list.stream()
//                .map(x -> x + 1)
//                .collect(Collectors.toSet());
//        System.out.println(list2);

//        Map<Integer ,String> mp = list.stream()
//                .collect(Collectors.toMap(
//                        x -> x.length(),
//                        x -> x
//                ));
//        System.out.println(mp);

//        Map<Integer ,List<String>> mp = list.stream()
//                .collect(Collectors.groupingBy(x -> x.length()));
//        System.out.println(mp);

//        Map<Integer ,List<String>> mp = list.stream()
//                .collect(Collectors.groupingBy(x -> x.length(),
//                        Collectors.mapping(x -> x.toLowerCase(), Collectors.toList())));
//        System.out.println(mp);

//        Map<Boolean ,List<Integer>> mp = list.stream()
//                .collect(Collectors.partitioningBy(x -> x % 2 == 0));
//        System.out.println(mp);

        String result = list.stream()
                .collect(Collectors.joining("-"));
        System.out.println(result);
    }
}
