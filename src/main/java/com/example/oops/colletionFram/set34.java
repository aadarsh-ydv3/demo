package com.example.oops.colletionFram;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class set34 {
    public static void main(String[] args) {
        // Constructors  of HashSet/ LikedHashSet

        Set<Integer> set = new LinkedHashSet<>(); // 16 size  replace --> HashSet

        // Initial capacity
        Set<Integer> set1 = new LinkedHashSet<>(100); // replace --> HashSet

        // Capacity, Load Factor
        Set<Integer> set2 = new LinkedHashSet<>(100, 0.8f);  // replace --> HashSet

        // USing another collection
        Set<Integer> set3 = new LinkedHashSet<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9));  // replace --> HashSet
    }
}
