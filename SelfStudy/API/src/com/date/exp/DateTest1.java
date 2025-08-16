package com.date.exp;

import java.util.Date;

public class DateTest1 {
    public static void main(String[] args) {
        //1.打印时间原点一年后的时间
        Date d1 = new Date(0L);
        long time = d1.getTime();
        time += 1000L *60 * 60 * 24 * 365;
        d1.setTime(time);
        System.out.println(d1);
    }
}
