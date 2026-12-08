package com.example.oops;

public class generic2 {
    public static void main(String[] args) {
//        Pair<Integer> p = new Pair<>(110 ,102);
        Pair<Integer, String> p = new Pair<>(23, "Aadarsh");
        System.out.println(p.first + "," + p.second);
    }
}
//
// Generic Class

//class Pair<T>{
//    T first;
//    T second;
//
//    Pair(T first , T second){
//        this.first = first;
//        this.second = second;
//    }
//}

// Generic Class

class Pair<T, U> {
    T first;
    U second;

    Pair(T first, U second) {
        this.first = first;
        this.second = second;
    }
}
