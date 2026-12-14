package com.example.oops.colletionFram;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class set33 {
    public static void main(String[] args) {
        Set<String> set = new HashSet<>();

        set.add("Adarsh");
        set.add("Rohit");
        set.add("Nikita");

        System.out.println(set.contains("Adarsh"));

        Map<Integer, String> map = new HashMap<>();

        map.put(101, "Adarsh");
        map.put(102, "Rohit");
        map.put(103, "Nikita");

        System.out.println(map.containsKey(101));
        System.out.println(map.get(103));
    }
}
