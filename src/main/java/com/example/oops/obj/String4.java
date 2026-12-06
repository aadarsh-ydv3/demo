package com.example.oops.obj;

public class String4 {
    public static void main(String[] args) {
        String s1 = new String();

        String s2 = new String("");

        String s3 = "Aadarsh";
        String s4 = new String(s3);

        // Char array
        char[] arr = {'A', 'a', 'd', 'a', 'r', 's', 'h', ' ', 'y', 'a', 'd', 'a', 'v'};
        String s5 = new String(arr);
        // arr[0]='B';

        // System.out.println(s5);

        // char aar subseet
        String s6 = new String(arr, 0, 7);
        //System.out.println(s6);

        byte[] arr2 = {97, 98, 99};
        String s7 = new String(arr2);

        // System.out.println(s7);

        // StringBuilder / StringBuffer
        StringBuffer sb = new StringBuffer("Hello");
        // StringBuilder sb = new StringBuilder("Hello");
        String s8 = new String(sb);

        System.out.println(s8);
    }
}
