package com.example.oops;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;

public class list {
    public static void main(String[] args) {
        Collection<Integer> c = new LinkedList<Integer>();//Hashset , ArrayDeque , TreeSet
        c.add(10);
        c.add(20);
        c.add(30);
        c.add(40);
        c.add(50);
        c.add(60);


//        List<Integer> list = new ArrayList<Integer>();
//        list.add(10);
//        list.add(20);
//        list.add(30);
//        list.add(40);
//        list.add(50);
//        list.add(60);

        Iterator<Integer> it = c.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }
}

// it = iterable
// 10,20,30,40,50,60
