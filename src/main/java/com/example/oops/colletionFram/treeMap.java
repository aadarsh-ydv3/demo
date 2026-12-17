package com.example.oops.colletionFram;

import java.util.TreeMap;

public class treeMap {
    public static void main(String[] args) {
        TreeMap<Integer, String> map = new TreeMap<>();

        map.put(101, "Aadarsh");
        map.put(102, "Binita");
        map.put(103, "Nilesh");

        // These Methods Are from SortedMap Interface

//        System.out.println(map.firstKey());
//        System.out.println(map.lastKey());
//
//        System.out.println(map.firstEntry());
//        System.out.println(map.lastEntry());

//        System.out.println(map.headMap(103));
//        System.out.println(map.tailMap(102));

//        System.out.println(map.subMap(101,103)):

        //Below Methods are from NavigableMap Interface

//        System.out.println(map.lowerKey(102));
//        System.out.println(map.higherKey(102));

//        System.out.println(map.ceilingKey(102));
//        System.out.println(map.floorKey(102));

//        System.out.println(map.lowerEntry(101));
//        System.out.println(map.higherEntry(101));
    }
}
