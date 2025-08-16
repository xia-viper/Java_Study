package com.Package.exp;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

//计算活了多少天
public class Test4 {
    public static void main(String[] args) throws ParseException {
        //出生年月日
        String birth = "2004-09-07";
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        Date d1 = sdf.parse(birth);
        long birthTime = d1.getTime();

        long today = System.currentTimeMillis();
        long gapTime = today - birthTime;
        System.out.println("我活了"+gapTime/1000/60/60/24+"天");

    }
}
