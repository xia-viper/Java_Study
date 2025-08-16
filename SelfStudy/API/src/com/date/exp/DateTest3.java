package com.date.exp;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateTest3 {
    public static void main(String[] args) throws ParseException {
        String birthday = "2024-09-07";
        //把字符串格式的时间转换为时间对象
        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");
        Date date = sdf1.parse(birthday);
        //格式化时间对象
        SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy年MM月dd日");
        String resUlt = sdf2.format(date);
        System.out.println(resUlt);

    }
}
