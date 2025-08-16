package com.date.exp;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateTest3_2 {
    public static void main(String[] args) throws ParseException {
        String bt = "2025-08-16";
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date d1 = sdf.parse(bt);
        SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy年M月dd日");
        String result = sdf1.format(d1);
        System.out.println(result + "我通过了大学英语六级考试");
    }
}
