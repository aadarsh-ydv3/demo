package com.example.oops;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class iterator2 {
    public static void main(String[] args) {
        List<Integer> names = new ArrayList<>();
        names.add(1);
        names.add(2);
        names.add(3);
        names.add(4);
        names.add(5);

        Iterator<Integer> it = names.iterator();

        while (it.hasNext()) {
            int value = it.next();
            if (value == 3) {
                names.remove(value);
            }
            System.out.println(it.next());
        }
    }
}

// Concurrent Modification Exception --> Fail Fast
