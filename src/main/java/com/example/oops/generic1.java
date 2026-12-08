package com.example.oops;

public class generic1 {
    public static void main(String[] args) {
        Box1<Integer> b1 = new Box1<>(10); // Type Argument
        Box1<String> s1 = new Box1<String>("Hello");
        Box1<Boolean> d1 = new Box1<>(true);

        System.out.println(b1.getValue());
        System.out.println(s1.getValue());
        System.out.println(d1.getValue());

//        String s2 = (String) b1.getValue();


    }
}
// Generic Class

class Box1<T> { // type parameter
    private T value;

    public Box1(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }
}