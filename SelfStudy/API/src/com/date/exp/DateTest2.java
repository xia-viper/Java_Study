package com.date.exp;

import java.util.Date;
import java.util.Random;

public class DateTest2 {
    public static void main(String[] args) {
        //2，定义两个任意时间，比较先后
        Random r = new Random();
        Date d1 = new Date(Math.abs(r.nextInt()));
        Date d2 = new Date(Math.abs(r.nextInt()));
        System.out.println(d1);
        System.out.println(d2);
        long time1 = d1.getTime();
        long time2 = d2.getTime();
        if(time1 > time2) {
            System.out.println("d1时间晚于d2");
        } else if(time1 < time2) {
            System.out.println("d1时间早于d2");
        } else {
            System.out.println("d1时间等于d2");
        }
    }
}