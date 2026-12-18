package com.example.oops.colletionFram;

import java.util.ArrayDeque;
import java.util.Queue;

public class queve35 {
    public static void main(String[] args) {
        Queue<Integer> queue = new ArrayDeque<>();

        // Single ended Queue

        // enqueue
//        queue.add(1); // exception
//        queue.offer(2); // false
//        queue.offer(3);

        // front access
        // System.out.println(queue.peek()); // return null
        // System.out.println(queue.element()); // exception

        //element remove
        queue.remove(); // unsafe (exception throw)
        queue.poll(); // safer (return null)
    }
}

// 3 2 1