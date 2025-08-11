package com.inter.player;

public class Test {
    public static void main(String[] args) {
        BasketballCoach bc = new BasketballCoach();
        bc.setName("波波维奇");
        bc.setAge(80);
        System.out.println("姓名：" + bc.getName() + "，年龄：" + bc.getAge());
        bc.teach();
        System.out.println("------------------");

        BasketballPlayer bp = new BasketballPlayer();
        bp.setName("杜兰特");
        bp.setAge(35);
        System.out.println("姓名：" + bp.getName() + "，年龄：" + bp.getAge());
        bp.study();
        System.out.println("------------------");

        PingpongCoach pc = new PingpongCoach();
        pc.setName("刘国梁");
        pc.setAge(40);
        System.out.println("姓名：" + pc.getName() + "，年龄：" + pc.getAge());
        pc.teach();
        pc.speakEnglish();
        System.out.println("------------------");

        PingpongPlayer pp = new PingpongPlayer();
        pp.setName("马龙");
        pp.setAge(34);
        System.out.println("姓名：" + pp.getName() + "，年龄：" + pp.getAge());
        pp.study();
        pp.speakEnglish();

    }
}
