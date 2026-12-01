package com.example.oops;

interface Pyment {
    void pay();
}
// Polymorphism


//interface Car11{
//    void drive();
//}
//
//abstract class Thar implements Car11{
//    @Override
//    abstract public void drive();
//}
//
//class BlackThar implements Car11{
//    @Override
//    public void drive() {}
//}

public class interfa1 {
    public static void main(String[] args) {
        Pyment p = new DebitCard();
        p.pay();
    }

}

class CreditCard implements Pyment {
    @Override
    public void pay() {
        System.out.println("Payment Via CreditCard");
    }
}

class DebitCard implements Pyment {
    @Override
    public void pay() {
        System.out.println("Payment Via DebitCard");
    }
}
