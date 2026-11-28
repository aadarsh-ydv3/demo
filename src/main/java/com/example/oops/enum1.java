package com.example.oops;

public class enum1 {
    public static void main(String[] args) {
//        int status = PaymentStatus.SUCCESS;
//
//        System.out.println(status);
//
//        int status1 = 100;
//        System.out.println(status1);
//
//        if(status == Roll.ADMIN);  // 2

        String status = PaymentStatus.SUCCESS;
        System.out.println(status);

        if (status == "success") ;
    }
}

// Payment status --> success failed pending
//final
class PaymentStatus {
    //    public static final int SUCCESS = 1;
//    public static final int FAILED = 2;
//    public static final int PENDING = 3;
    public static final String SUCCESS = "Success";
    public static final String FAILED = "Failed";
    public static final String PENDING = "Pending";
}

class Roll {
    public static final int ADMIN = 1;
    public static final int USER = 2;
    public static final int MANAGER = 2;

}