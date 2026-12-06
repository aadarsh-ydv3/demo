package com.example.oops;

public class String5 {
    public static void main(String[] args) {

        String s1 = new String("Aadarsh");
        String s2 = new String("abe");

        // String s1 = new  String("     ");


        // Length / Emptiness
//        System.out.println(s1.length()); // 6
//        System.out.println(s1.isEmpty()); // false
//        System.out.println(s1.isBlank()); // false

//        System.out.println(s1.length()); // 5
//        System.out.println(s1.isEmpty()); // false
//        System.out.println(s1.isBlank()); // true

        // Charater sccess
        // System.out.println(s1.charAt(3));
        char[] arr = s1.toCharArray(); //{'a','a','d','a','r','s','h'}

        // Camparison
        // System.out.println(s1.equals(s2));
        // System.out.println(s1.equalsIgnoreCase(s2));

        //Lexicographical comparison -> Dictionary
        // System.out.println(s1.compareTo(s2));

        // Searching
        System.out.println(s1.contains("rsh")); // true
        System.out.println(s1.indexOf("rsh"));
    }
}
//compareTo() -> -ve , 0 ,+ve
