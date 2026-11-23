package com.example.oops;

public class anonymous {
    public static void main(String[] args) {
        // Person3 p3 = new Person3();
        // p3.introduce();

        // Person3 p4 = new Guest3();
        // p4.introduce();

        Person3 p5 = new Person3() { // Anonymouse class

            String name = "Aadarsh";

            @Override
            void introduce() {
                greet();
                System.out.println("Hii , i am " + name);
            }

            void greet() {
                System.out.println("Hello");
            }
        };
        p5.introduce();
        //p5.greet();


    }
}

class Person3 {
    void introduce() {
        System.out.println("Hii , I am a person");
    }
}

//class Guest3 extends Person3{
//    @Override
//    void introduce(){
//        System.out.println("Hii , I am a guest");
//    }
//}
