package com.Package.exp;

import java.time.LocalDate;

public class Test5_2 {
    //JDK8
    public static void main(String[] args) {
        //设定时间
        LocalDate ld1 = LocalDate.of(2020,3,1);
        //把时间往前减一天
        LocalDate ld2 = ld1.minusDays(1);
        int day1 = ld2.getDayOfMonth();
        System.out.println(day1);

        System.out.println(ld1.isLeapYear());  //判断是否是闰年
    }
}
