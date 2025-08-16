package com.date.exp;

import java.util.Date;

public class DateDome1 {
    public static void main(String[] args) {
        //创建一个对象白送hi时间
        Date d1 = new Date();
        System.out.println(d1);

        //创建一个对象表示你指定的时间
        Date d2 = new Date(0L);
        System.out.println(d2);//1970年1月1日08:00:00

        //setTime()修改时间
        d2.setTime(1000L);
        System.out.println(d2);

        //getTime()获取时间的毫秒值
        long time = d2.getTime();
        System.out.println(time);
    }

}
