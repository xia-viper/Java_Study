package com.time.exp;

import java.time.LocalDate;

public class Dome1 {
    public static void main(String[] args) {
        LocalDate noeDate = LocalDate.now();
        System.out.println("当前日期：" + noeDate);
        //指定日期
        LocalDate IdDate = LocalDate.of(1949,10,1);
        System.out.println("新中国成立日期：" + IdDate);
        //获取年份
        int year = IdDate.getYear();
        System.out.println("新中国成立年份：" + year);
        int month = IdDate.getMonthValue(); //获取月份
        System.out.println("新中国成立月份：" + month);
        //获取日期
        int day = IdDate.getDayOfMonth();
        System.out.println("新中国成立日期：" + day);
        //获取星期
        int week = IdDate.getDayOfWeek().getValue();
        System.out.println("新中国成立星期：" + week);
    }
}
