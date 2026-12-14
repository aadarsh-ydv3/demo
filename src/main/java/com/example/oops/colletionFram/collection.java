package com.example.oops.colletionFram;

import java.util.ArrayList;
import java.util.Collection;

public class collection {
    public static void main(String[] args) {
        Collection<Integer> c = new ArrayList<>();
        c.add(1);
        c.add(2);
        c.add(3);


        // size()
//        int m = c.size();
//        System.out.println(c.size());
//
//        System.out.println(c.isEmpty()); // c.size == 0

        //Boolean contains (Object o)
//        System.out.println(c.contains(1));

        //iterator --> Iterator

        //Object[] toArray();

        //Object[] obj = c.toArray()
//        for (Object o : obj) {
//            System.out.println(o);
//        }

        //To
        // T  [] toArray(t[] a)

//        Integer[] arr2 = new Integer[0];
//        Integer[] arr = c.toArray(arr2); //new Integer[0]
//        for (Integer i : arr) {
//            System.out.println(i);
//            }
        //boolean add(E e)
//        boolean b = c.add(4);
//        System.out.println(b);

        // boolean remove(Object obj)

//        System.out.println(c.remove(3));
//        for (Integer i : c) {
//            System.out.println(i);
//            }

        // boolean add(Collection<? extends E> c)
//        c.addAll(List.of(5,6,7,8,9));
//
//        System.out.println(c);

        // boolean containsAll(Collection<?> c);
        // System.out.println(c.containsAll(List.of(1,2,3)));

        // boolean removeAll(Collection<?> c);

        // boolean retainAll(Collection<?> c) --> Intersection

//        c.removeAll(List.of(1,2));
//        System.out.println(c);

//        c.retainAll(List.of(1,2));
//        System.out.println(c);

        // clear()
        c.clear();
        System.out.println(c);

        // equals(), hashCode()
    }
}

// add, remove, addAll, removeAll, retainAll, contains, containsAll, toArray, iterator
// size, isEmpty
