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
//        System.out.println(s1.contains("rsh")); // true
//        System.out.println(s1.indexOf("rsh"));
//        System.out.println(s1.lastIndexOf("rsh"));
//        System.out.println(s1.startsWith("Aad"));

        //Extraction / transformation

//        System.out.println(s1.substring(1,4));
//        System.out.println(s1.trim());
//        System.out.println(s1.strip()); // unicode friendly
//        System.out.println(s1.repeat(3));
//        System.out.println(s1.replace("Aad" , "bin"));
//        System.out.println(s1.replaceAll("Aa","Bi"));

//        String s3 = "Aadarsh, Binit, Nilesh";
//        String[] arr1 = s3.split(",");
//        for(String s: arr1){
//            System.out.println(s);
//        }

        // System.out.println(String.join ("-","a","b","c")); // a-b-c

        //Conversion
        String s4 = new String(String.valueOf(10));

//        byte[] arr2 = s1.getBytes();
//        for(byte b : arr2){
//            System.out.print(b + ",");
//        }

        // Advance --> intern(), formate
//        String s5 = new String("Hello"); // s5 <-- heap & String pool {Hello}
//        String s6 = s5.intern(); // String pool : "Hello" <-- s6
//
//        System.out.println(s5 == s6);

        //Format
        String name = "Aadarsh";
        int age = 22;

        // Hello Aadarsh , your age is 23;
        System.out.println("Hello" + " " + name + "," + " " + "your age is" + " " + age);
        System.out.println(String.format("Hello %s, your age is %s", name, age));

    }
}
//compareTo() -> -ve , 0 ,+ve
