package com.example.oops.colletionFram;

import java.util.TreeSet;


public class sortedNavigableMeth {
    public static void main(String[] args) {
        //TreeSet

        TreeSet<Integer> set = new TreeSet<>(); // NavigableSet , SortedSet

        // Set<Integer> set2 = new TreeSet<>(List.of(2,5,7,9));

        set.add(80);
        set.add(23);
        set.add(10);
        set.add(90);
        set.add(50);

//        // SortedSet Interface O(log N)
//       System.out.println("set1: " + set.first());
//       System.out.println("set1: " + set.last());
//        System.out.println(set.headSet(80));
//
//        // fromElement is inclusive
//        System.out.println(set.tailSet(80));
//
//        // fromElement is inclusive and toElement is Exclusive
//        System.out.println(set.subSet(23,80));

        // Navigable Set

        // largest number smaller than 80
        // System.out.println(set.lower(80));

        // greatest element less than or equal to 80
        // System.out.println(set.floor(80));

        // smallest number greater than 80
        // System.out.println(set.higher(80));

        // smallest number greater than or equal to 80
        // System.out.println(set.ceiling(80));

//        System.out.println(set.pollFirst());
//        System.out.println(set.pollLast());

//        System.out.println(set.descendingSet());
//
//        Iterator<Integer> it = set.descendingIterator();
//
//        while (it.hasNext()) {
//            System.out.println(it.next());
//        }

        System.out.println(set.headSet(80, true));
        System.out.println(set.tailSet(80, false));
        System.out.println(set.subSet(10, false, 80, true));

    }
}
