package com.Package.exp;

import java.util.Calendar;

public class Test5 {
    public static void main(String[] args) {
        //判断年份是否是闰年
        //计算二月有多少天来判断闰年
        Calendar c = Calendar.getInstance();
        c.set(2050, 2, 1);
        c.add(Calendar.DAY_OF_MONTH, -1);
        int day = c.get(Calendar.DAY_OF_MONTH);
        System.out.println(day);
        if (day == 29) {
            System.out.println(c.get(Calendar.YEAR) + "年是闰年");
        } else {
            System.out.println(c.get(Calendar.YEAR) + "年不是闰年");
        }
    }
}