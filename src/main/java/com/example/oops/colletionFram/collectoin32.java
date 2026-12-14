package com.example.oops.colletionFram;

import java.util.ArrayList;
import java.util.List;

public class collectoin32 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

//        System.out.println(list.get(1));

//        list.set(1, 4);

//        list.addAll(0, List.of(4, 5, 6));
//        System.out.println(list);

//        list.remove(2);
//        System.out.println(list);

//        list.indexOf(2);
//        list.lastIndexOf(3);

//        ListIterator it = list.listIterator();
//        while (it.hasNext()) {
//            System.out.println(it.next());
//        }

//        ListIterator it = list.listIterator(3);
//        while (it.hasPrevious()) {
//            System.out.println(it.previous());
//        }

//        ListIterator it = list.listIterator(3);
//        while (it.hasPrevious()) {
//            System.out.println(it.previousIndex());
//            it.previous();
//        }

        List l = List.of(1, 2, 3, 4, 5, 6, 7, 8);
        // l.add(9);

        List<Integer> l2 = List.copyOf(l);
        //  l2.add(9);
        System.out.println(l2);
    }
}
