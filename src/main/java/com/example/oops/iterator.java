package com.example.oops;

import java.util.Iterator;

public class iterator {
    public static void main(String[] args) {
        String[] names = {"Aadarsh", "Sohan", "Nilesh", "Binita"};
        NameContainer conatiner = new NameContainer(names);

//        Iterator<String> it = conatiner.iterator();
//
//        while(it.hasNext()){
//            System.out.println(it.next());
//        }

        // Enhaced for loops

        for (String name : names) {
            System.out.println(name);
        }
    }
}

class NameContainer implements Iterable<String> {
    private String[] names;
    private int size;

    NameContainer(String[] names) {
        this.names = names;
        this.size = this.names.length;
    }

    // anonymos class
    @Override
    public Iterator<String> iterator() {
        return new Iterator<String>() {
            private int pos = 0;

            @Override
            public boolean hasNext() {
                return pos < size;
            }

            @Override
            public String next() {
                return names[pos++];
            }
        };
    }

//    private class NameContainerIterator implements Iterator<String> {
//        private int pos = 0;
//        @Override
//        public  boolean hasNext() {
//           return pos < size;
//        }
//
//        @Override
//        public String next() {
//            return names[pos++];
//        }
//    }
}
