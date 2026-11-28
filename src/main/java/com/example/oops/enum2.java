package com.example.oops;

enum PaymentStatus2 {
    SUCCESS,
    FAILED,
    PENDING;
}

public class enum2 {
    public static void main(String[] args) {
        int status = PaymentStatus1.SUCCESS;

        // PaymentStatus2 status = PaymentStatus2.FAILED;
        // PaymentStatus2 status = PaymentStatus2.PENDING; // error --> 100
        //  System.out.println(status.name());

    }
}

class PaymentStatus1 {
    public static final int SUCCESS = 1;
    public static final int FAILED = 2;
    public static final int PENDING = 3;
}
