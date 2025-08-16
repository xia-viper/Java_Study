package com.date.exp;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateDome2 {
    public static void main(String[] args) {
        //SimpleDateFormat的使用：把时间格式设置成自己喜欢的格式
        //空参构造
        SimpleDateFormat sdf1 = new SimpleDateFormat(); //未指定格式
        Date d1 = new Date(0L);
        String str1 = sdf1.format(d1);
        System.out.println(str1);

        //带参构造
        SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); //2023-09-07 21:22:59
        Date d2  = new Date(0L);
        String str2 = sdf2.format(d2);
        System.out.println(str2);

        SimpleDateFormat sdf3 = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss E"); //E代表星期几
        Date d3  = new Date(0L);
        long time = d3.getTime();
        //30天后的时间
        time += 1000L * 60 * 60 * 24 *30;
        d3.setTime(time);
        String str3 = sdf3.format(d3);
        System.out.println(str3);
    }
}
