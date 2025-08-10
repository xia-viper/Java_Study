package com.example.opi;

public class PhoneTest {
    public static void main(String[] args) {
        Phone p = new Phone();
        p.brand = "小米";
        p.price = 1999.9;

        System.out.println(p.brand);
        System.out.println(p.price);
        p.call();
        p.playGame();
        System.out.println("==================");
        Phone p2 = new Phone();
        p2.brand = "OPPO";
        p2.price = 1999.9;
        System.out.println(p2.brand);
        System.out.println(p2.price);
        p2.call();
        p2.playGame();
        p2.sendMessage();
    }
}
