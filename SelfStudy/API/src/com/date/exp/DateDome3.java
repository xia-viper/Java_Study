package com.date.exp;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateDome3 {
    public static void main(String[] args) throws ParseException {
        //SimpleDateFormat的使用：把字符串格式的时间转换为时间对象
        //创建一个字符串表示时间
        String str = "2025-08-16 09:37:45";
        //创建对象格式要与字符串的的格式完全一致
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = sdf.parse(str);
        System.out.println(date);
        System.out.println(date.getTime()); //获取时间的毫秒值
    }
    public static void method(){

    }
}
