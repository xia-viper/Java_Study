package com.example.opi;

public class GirlfriendTest {
    public static void main(String[] args) {
        Girlfriend gf = new Girlfriend();
        gf.gender = "女";
        gf.age = 18;
        gf.name = "椰子";
        System.out.println(gf.gender);
        System.out.println(gf.age);
        System.out.println(gf.name);
        gf.sleep();
        gf.playGame();
        gf.shop();
        System.out.println("=================");
        Girlfriend gf2 = new Girlfriend();
        gf2.gender = "女";
        gf2.age = 20;
        gf2.name = "印章";
        System.out.println(gf2.gender);
        System.out.println(gf2.age);
        System.out.println(gf2.name);
        gf2.sleep();
        gf2.playGame();
        gf2.shop();
    }
}
